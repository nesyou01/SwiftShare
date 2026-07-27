package com.nesyou.swiftshare.ui.filepicker

import androidx.compose.runtime.Composable
import com.nesyou.swiftshare.ui.navigation.FilesPickerScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class FilesPickerPresenter(
    @Assisted private val navigator: Navigator,
) : Presenter<FilesPickerState> {

    @Composable
    override fun present(): FilesPickerState {

        return FilesPickerState(
        ) { event ->
            when (event) {
                FilesPickerEvent.PopBackStack -> navigator.pop()
            }
        }
    }
}


@Inject
class FilesPickerPresenterFactory(
    private val mainPresenter: (Navigator) -> FilesPickerPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is FilesPickerScreen -> mainPresenter(navigator)
        else -> null
    }

}
