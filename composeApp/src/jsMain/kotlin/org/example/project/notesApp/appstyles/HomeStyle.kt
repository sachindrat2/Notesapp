package org.example.project.notesApp.appstyles

// HomeStylesheet.kt

import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.css.selectors.*

object Homestylesheet : StyleSheet() {

    val container by style {
        height(100.vh)
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        padding(32.px)
        boxSizing("border-box")
    }

    val title by style {
        color(Color("#1f2937"))
        fontSize(32.px)
        marginBottom(8.px)
        textAlign("center")
    }

    val subtitle by style {
        color(Color("#4b5563"))
        fontSize(18.px)
        marginBottom(24.px)
        textAlign("center")
        maxWidth(500.px)
    }

    val notesGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(auto-fill, minmax(200px, 1fr))")
        gap(16.px)
        justifyContent(JustifyContent.Center)
        width(100.percent)
        maxWidth(800.px)
    }

    val noteCard by style {
        backgroundColor(Color.white)
        padding(16.px)
        borderRadius(12.px)

        property("box-shadow", "0px 6px 20px rgba(0, 0, 0, 0.2)")
        textAlign("center")
    }

    val fab by style {
        position(Position.Fixed)
        bottom(32.px)
        right(32.px)
        width(64.px)
        height(64.px)
        borderRadius(50.percent)
        backgroundColor(Color("#3b82f6"))
        color(Color.white)

        fontSize(32.px)
        cursor("pointer")
        property("box-shadow", "0px 4px 8px rgba(0, 0, 0, 0.2)")

    }

    val popup by style {
        position(Position.Fixed)
        top(0.px)
        left(0.px)
        width(100.percent)
        height(100.percent)
        backgroundColor(rgba(0, 0, 0, 0.5))
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
    }

    val popupContent by style {
        backgroundColor(Color.white)
        padding(24.px)
        borderRadius(16.px)
        width(300.px)
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(16.px)
        textAlign("center")
    }

    val popupInput by style {
        padding(8.px)
        fontSize(16.px)
        borderRadius(8.px)
        borderWidth(1.px)
        property("border", "1px solid #d1d5db")
        width(100.percent)
        boxSizing("border-box")
    }

    val popupButton by style {
        padding(12.px)
        backgroundColor(Color("#10b981"))
        color(Color.white)
        borderRadius(8.px)
        fontSize(16.px)
        cursor("pointer")
    }
}
