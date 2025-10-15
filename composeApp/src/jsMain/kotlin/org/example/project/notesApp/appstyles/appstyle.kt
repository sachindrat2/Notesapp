package org.example.project.notesApp.appstyles


import org.jetbrains.compose.web.css.*

object HomeStylesheet : StyleSheet() {

    // Centralized content
    val content by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        textAlign("center")
        minHeight(100.vh)
        backgroundColor(rgb(245, 245, 245))
        padding(32.px)
    }

    // Main headline
    val title by style {
        fontSize(32.px)
        fontWeight("bold")
        color(rgb(44, 62, 80))
        marginBottom(16.px)

        media("screen and (max-width: 768px)") {
            self { fontSize(24.px) }
        }
    }

    // Subtitle or intro paragraph
    val subtitle by style {
        fontSize(18.px)
        color(rgb(90, 90, 90))
        marginBottom(40.px)
        maxWidth(600.px)
        property("line-height", "1.5")
    }

    // Buttons section
    val buttonContainer by style {
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        gap(20.px)
        flexWrap(FlexWrap.Wrap)
    }

    // Button style
    val homeButton by style {
        padding(14.px, 28.px)
        borderRadius(8.px)
        border(0.px)
        fontSize(16.px)
        backgroundColor(rgb(41, 128, 185))
        color(Color.white)
        cursor("pointer")
        property("transition", "all 0.3s ease")

        hover {
            backgroundColor(rgb(52, 152, 219))
        }

        media("screen and (max-width: 768px)") {
            self {
                width(80.percent)
                textAlign("center")
                padding(16.px)
            }
        }
    }
}
