@file:OptIn(InternalResourceApi::class)

package activetrack.shared.generated.resources

import kotlin.OptIn
import kotlin.String
import kotlin.collections.MutableMap
import org.jetbrains.compose.resources.FontResource
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.ResourceItem

private const val MD: String = "composeResources/activetrack.shared.generated.resources/"

internal val Res.font.montserrat_black: FontResource by lazy {
      FontResource("font:montserrat_black", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_black.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_bold: FontResource by lazy {
      FontResource("font:montserrat_bold", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_bold.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_extrabold: FontResource by lazy {
      FontResource("font:montserrat_extrabold", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_extrabold.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_extralight: FontResource by lazy {
      FontResource("font:montserrat_extralight", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_extralight.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_light: FontResource by lazy {
      FontResource("font:montserrat_light", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_light.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_medium: FontResource by lazy {
      FontResource("font:montserrat_medium", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_medium.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_regular: FontResource by lazy {
      FontResource("font:montserrat_regular", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_regular.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_semi_bold: FontResource by lazy {
      FontResource("font:montserrat_semi_bold", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_semi_bold.ttf", -1, -1),
      ))
    }

internal val Res.font.montserrat_thin: FontResource by lazy {
      FontResource("font:montserrat_thin", setOf(
        ResourceItem(setOf(), "${MD}font/montserrat_thin.ttf", -1, -1),
      ))
    }

@InternalResourceApi
internal fun _collectCommonMainFont0Resources(map: MutableMap<String, FontResource>) {
  map.put("montserrat_black", Res.font.montserrat_black)
  map.put("montserrat_bold", Res.font.montserrat_bold)
  map.put("montserrat_extrabold", Res.font.montserrat_extrabold)
  map.put("montserrat_extralight", Res.font.montserrat_extralight)
  map.put("montserrat_light", Res.font.montserrat_light)
  map.put("montserrat_medium", Res.font.montserrat_medium)
  map.put("montserrat_regular", Res.font.montserrat_regular)
  map.put("montserrat_semi_bold", Res.font.montserrat_semi_bold)
  map.put("montserrat_thin", Res.font.montserrat_thin)
}
