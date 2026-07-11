package tech.sumato.kmptemplate

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import org.koin.compose.KoinApplication
import tech.sumato.kmptemplate.data.dashboard.di.DashboardDataModule
import tech.sumato.kmptemplate.designsystem.theme.KMPTemplateTheme
import tech.sumato.kmptemplate.feature.dashboard.di.DashboardFeatureModule
import tech.sumato.kmptemplate.feature.dashboard.presentation.DashboardRoute

@Composable
fun App() {
    KoinApplication(application = {
        modules(
            DashboardDataModule,
            DashboardFeatureModule,
        )
    }) {
        KMPTemplateTheme {
            DashboardRoute()
        }
    }
}
