package org.example.project.notesApp.appstyles


import org.jetbrains.compose.web.css.*

object LoginStylesheet : StyleSheet() {

    val page by style {
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        height(100.vh)
        backgroundColor(rgb(245, 245, 245))
    }

    val loginCard by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        alignItems(AlignItems.Center)
        padding(32.px)
        borderRadius(12.px)
        backgroundColor(Color.white)
        property("box-shadow", "0px 4px 12px rgba(0,0,0,0.1)")
        width(320.px)

        media("screen and (max-width: 768px)") {
            self { width(90.percent) }
        }
    }

    val appIcon by style {
        width(80.px)
        height(80.px)
        marginBottom(24.px)
    }

    val loginInput by style {
        width(100.percent)
        padding(12.px)
        marginBottom(16.px)
        fontSize(16.px)
        border(1.px, LineStyle.Solid, rgb(200, 200, 200))
        borderRadius(8.px)
        property("outline", "none")
        property("transition", "border-color 0.3s ease")

        focus {
            property("border-color", "rgb(41, 128, 185)")
        }
    }

    val toggleButton by style {
        position(Position.Absolute)
        top(50.percent)
        right(12.px)
        property("transform", "translateY(-50%)")
        backgroundColor(Color.transparent)
        border(0.px)
        cursor("pointer")
        fontSize(14.px)
        color(rgb(41, 128, 185))
    }

    val loginButton by style {
        width(100.percent)
        padding(12.px)
        fontSize(16.px)
        fontWeight("bold")
        borderRadius(8.px)
        border(0.px)
        backgroundColor(rgb(41, 128, 185))
        color(Color.white)
        cursor("pointer")
        property("transition", "background-color 0.3s ease")

        hover {
            backgroundColor(rgb(52, 152, 219))
        }
    }

    val errorText by style {
        color(rgb(231, 76, 60))
        fontSize(14.px)
        marginBottom(12.px)
        textAlign("center")
    }
}
