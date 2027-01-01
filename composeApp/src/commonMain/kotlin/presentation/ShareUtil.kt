package presentation

import androidx.compose.runtime.Composable

/** Returns a function that opens the platform share sheet with the given plain text. */
@Composable
expect fun rememberShareText(): (String) -> Unit
