package presentation

import androidx.compose.runtime.Composable

/** Handles the system back button/gesture (Android). No-op on platforms without one. */
@Composable
expect fun PlatformBackHandler(enabled: Boolean = true, onBack: () -> Unit)
