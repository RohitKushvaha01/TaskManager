package com.rk.taskmanager.settings

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.FormatListBulleted
import androidx.compose.material.icons.outlined.Android
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rk.components.compose.preferences.base.PreferenceLayout
import com.rk.components.compose.preferences.base.PreferenceTemplate
import com.rk.components.compose.preferences.category.PreferenceCategory
import com.rk.commons.strings
import kotlinx.coroutines.DelicateCoroutinesApi
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import com.rk.bridge.bridge


@OptIn(
    ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class,
    DelicateCoroutinesApi::class
)
@Composable
fun SettingsScreen(modifier: Modifier = Modifier, navController: NavController) {

    val activity = LocalActivity.current

    PreferenceLayout(
        modifier = modifier,
        label = stringResource(strings.settings),
    ) {


        PreferenceCategory(
            label = stringResource(strings.daemon),
            description = stringResource(strings.daemon_desc),
            startWidget = {
                Icon(imageVector = Icons.Outlined.Android,null, tint = MaterialTheme.colorScheme.primary)
            },
            onNavigate = {
                navController.navigate(SettingsRoutes.Daemon.route)
                         },
        )
        PreferenceCategory(
            label = stringResource(strings.graph),
            description = stringResource(strings.graph_desc),
            startWidget = {
                Icon(imageVector = Icons.Outlined.MonitorHeart,null, tint = MaterialTheme.colorScheme.primary)
            },
            onNavigate = {
                navController.navigate(SettingsRoutes.Graphs.route)
            },
        )


        PreferenceCategory(
            label = stringResource(strings.procs),
            description = stringResource(strings.procs_desc),
            startWidget = {
                Icon(imageVector = Icons.AutoMirrored.Outlined.FormatListBulleted,null, tint = MaterialTheme.colorScheme.primary)
            },
            onNavigate = {
                navController.navigate(SettingsRoutes.Procs.route)
            },
        )

        PreferenceCategory(
            label = stringResource(strings.themes),
            description = stringResource(strings.themes_desc),
            startWidget = {
                Icon(imageVector = Icons.Outlined.ColorLens,null, tint = MaterialTheme.colorScheme.primary)
            },
            onNavigate = {
                navController.navigate(SettingsRoutes.Themes.route)
            },
        )

        PreferenceCategory(
            label = stringResource(strings.units),
            description = stringResource(strings.units_desc),
            startWidget = {
                Icon(imageVector = Icons.Outlined.Straighten,null, tint = MaterialTheme.colorScheme.primary)
            },
            onNavigate = {
                navController.navigate(SettingsRoutes.Units.route)
            },
        )

        PreferenceCategory(
            label = stringResource(strings.pro_version),
            description = stringResource(strings.pro_version_desc),
            startWidget = {
                Icon(imageVector = Icons.Outlined.Star,null, tint = MaterialTheme.colorScheme.primary)
            },
            enabled = bridge != null,
            onNavigate = {
                navController.navigate(SettingsRoutes.ProVersion.route)
            },
        )

        // Shown only when the Pro module says a consent choice has to remain
        // reachable. The open source build has no bridge, so this row simply
        // never exists there.
        if (bridge?.isAdPrivacyOptionsRequired() == true) {
            PreferenceCategory(
                label = stringResource(strings.ad_privacy_options),
                description = stringResource(strings.ad_privacy_options_desc),
                startWidget = {
                    Icon(imageVector = Icons.Outlined.PrivacyTip, null, tint = MaterialTheme.colorScheme.primary)
                },
                onNavigate = {
                    activity?.let { bridge?.showAdPrivacyOptions(it) }
                },
            )
        }

        PreferenceCategory(
            label = stringResource(strings.about),
            description = stringResource(strings.about_desc),
            startWidget = {
                Icon(imageVector = Icons.Outlined.Info,null, tint = MaterialTheme.colorScheme.primary)
            },
            onNavigate = {
                navController.navigate(SettingsRoutes.About.route)
            },
        )

    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SelectableCard(
    modifier: Modifier = Modifier,
    selected: Boolean,
    label: String,
    description: String? = null,
    onClick: () -> Unit,
    isEnaled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    PreferenceTemplate(
        modifier = modifier.combinedClickable(
            enabled = isEnaled,
            indication = ripple(),
            interactionSource = interactionSource,
            onClick = onClick
        ),
        contentModifier = Modifier
            .fillMaxHeight()
            .padding(vertical = 16.dp)
            .padding(start = 16.dp),
        title = { Text(fontWeight = FontWeight.Medium, text = label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        description = { description?.let { Text(it) } },
        enabled = isEnaled,
        applyPaddings = false,
        endWidget = null,
        startWidget = {
            RadioButton(selected = selected, onClick = onClick, modifier = Modifier.padding(start = 8.dp))
        }
    )
}


val FeatherHeart: ImageVector
    get() {
        if (_FeatherHeart != null) return _FeatherHeart!!

        _FeatherHeart = ImageVector.Builder(
            name = "heart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color.Transparent),
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(20.84f, 4.61f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.78f, 0f)
                lineTo(12f, 5.67f)
                lineToRelative(-1.06f, -1.06f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.78f, 7.78f)
                lineToRelative(1.06f, 1.06f)
                lineTo(12f, 21.23f)
                lineToRelative(7.78f, -7.78f)
                lineToRelative(1.06f, -1.06f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -7.78f)
                close()
            }
        }.build()

        return _FeatherHeart!!
    }

private var _FeatherHeart: ImageVector? = null