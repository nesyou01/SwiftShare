package com.nesyou.swiftshare.ui.send.utils

import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionDelegate

internal expect val storageDelegate: PermissionDelegate

object StoragePermission : Permission {
    override val delegate get() = storageDelegate
}


val Permission.Companion.STORAGE get() = StoragePermission
