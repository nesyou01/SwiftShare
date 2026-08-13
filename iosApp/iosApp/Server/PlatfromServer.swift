//
//  PlatfromServer.swift
//  iosApp
//
//  Created by Youness Lagmah on 8/4/26.
//

import Shared
import Foundation
import Telegraph

class PlatformLocalServer: LocalServer {
    
    private var server: Server?
    private var serverPort: Int = 0
    private var identity: CertificateIdentity?
    private var caCertificate: Certificate?
    private var appRouting: CommonRouting
    
    // MARK: - Init
    
    init(appRouting: CommonRouting) {
        self.appRouting = appRouting
        setupCertificates()
    }
    
    private func setupCertificates() {
        // Load CA certificate (DER format)
        guard let caCertURL = Bundle.main.url(forResource: "ca", withExtension: "der"),
              let ca = Certificate(derURL: caCertURL) else {
            print("[PlatformServer] Warning: CA certificate not found in bundle")
            return
        }
        
        // Load server identity (PKCS12 format)
        guard let p12URL = Bundle.main.url(forResource: "server", withExtension: "p12"),
              let id = CertificateIdentity(p12URL: p12URL, passphrase: "your_passphrase") else {
            print("[PlatformServer] Warning: Server identity (p12) not found in bundle")
            return
        }
        
        self.caCertificate = ca
        self.identity = id
    }
    
    // MARK: - ConnectionServer
    
    func getServerPort() async throws -> KotlinInt {
        guard server != nil else {
            throw PlatformServerError.serverNotRunning
        }
        return KotlinInt(value: Int32(serverPort))
    }
    
    func start(port: Int32) async throws {
        // Stop any existing server first
        if server != nil {
           return
        }
        
        guard let identity = identity, let caCertificate = caCertificate else {
            throw PlatformServerError.certificatesNotLoaded
        }
        
        let newServer = Server(identity: identity, caCertificates: [caCertificate])
        setupRoutes(on: newServer)
        
        do {
            try newServer.start(port: Int(port))
            self.server = newServer
            self.serverPort = newServer.port
            print("[PlatformServer] HTTPS server started on port \(self.serverPort)")
        } catch {
            throw PlatformServerError.startFailed(underlying: error)
        }
    }
    
    func stop() async throws {
        guard let server = server else { return }
        server.stop()
        self.server = nil
        self.serverPort = 0
        print("[PlatformServer] HTTPS server stopped")
    }
    
    // MARK: - Routes
    private func setupRoutes(on server: Server) {
        self.appRouting.routes.forEach { route in
            server.route(toHttpMethod(common: route.method), route.path) { request in
                do {
                    let data = String(data: request.body, encoding: .utf8)
                    let response = try self.runBlocking {
                        try await route.body.invoke(p1: data) as! CommonHttpResponse
                    }
                    
                    return HTTPResponse(
                        HTTPStatus(code: Int(response.statusCode.value), phrase: ""),
                        body: response.response.toData()
                    )
                } catch {
                    return HTTPResponse(.internalServerError)
                }
            }
            
        }
    }
    
    private func toHttpMethod(common: CommonHttpMethod) -> HTTPMethod {
        switch common {
            case .post:
                return .POST
            default:
                return .GET
        }
    }

    private func runBlocking<T>(
        _ operation: @escaping () async throws -> T
    ) throws -> T {
        let semaphore = DispatchSemaphore(value: 0)

        var result: Result<T, Error>!

        Task {
            defer { semaphore.signal() }

            do {
                result = .success(try await operation())
            } catch {
                result = .failure(error)
            }
        }

        semaphore.wait()
        return try result.get()
    }
}

extension KotlinByteArray {
    func toData() -> Data {
        var bytes = [UInt8](repeating: 0, count: Int(size))

        for i in 0..<Int(size) {
            bytes[i] = UInt8(bitPattern: get(index: Int32(i)))
        }

        return Data(bytes)
    }
}

// MARK: - Errors

enum PlatformServerError: LocalizedError {
    case serverNotRunning
    case certificatesNotLoaded
    case startFailed(underlying: Error)
    
    var errorDescription: String? {
        switch self {
        case .serverNotRunning:
            return "Server is not running"
        case .certificatesNotLoaded:
            return "TLS certificates could not be loaded from the app bundle"
        case .startFailed(let error):
            return "Failed to start server: \(error.localizedDescription)"
        }
    }
}
