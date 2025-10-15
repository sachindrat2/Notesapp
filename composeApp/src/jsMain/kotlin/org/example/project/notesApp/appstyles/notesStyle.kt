package org.example.project.notesApp.appstyles

import org.jetbrains.compose.web.ExperimentalComposeWebApi
import org.jetbrains.compose.web.css.*

object NotesStylesheet : StyleSheet() {

    // Container for all notes
    val notesContainer by style {
        display(DisplayStyle.Flex)
        flexWrap(FlexWrap.Wrap)
        justifyContent(JustifyContent.Center)
        gap(24.px)
        padding(16.px)

        media("screen and (max-width: 768px)") {
            self {
                flexDirection(FlexDirection.Column)
                alignItems(AlignItems.Center)
            }
        }
    }
    val content by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        padding(32.px)
        backgroundColor(rgb(245, 245, 245))
        minHeight(100.vh)
    }

    val buttonStyle by style {
        padding(12.px, 24.px)
        fontSize(16.px)
        borderRadius(8.px)
        border(0.px)
        backgroundColor(rgb(41, 128, 185)) // blue tone
        color(Color.white)
        cursor("pointer")
        property("transition", "all 0.3s ease")

        hover {
            backgroundColor(rgb(52, 152, 219))
        }

        media("screen and (max-width: 768px)") {
            self {
                width(100.percent)
                textAlign("center")
                padding(14.px, 0.px)
            }
        }
    }

    // Individual note card
    @OptIn(ExperimentalComposeWebApi::class)
    val noteCard by style {
        backgroundColor(Color.white)
        borderRadius(12.px)
        padding(24.px)
        width(260.px)
        property("box-shadow", "0px 2px 8px rgba(0,0,0,0.1)")
        cursor("pointer")
        property("transition", "all 0.3s ease")

        hover {
            property("box-shadow", "0px 4px 12px rgba(0,0,0,0.15)")
            transform { scale(1.03) }
        }

        media("screen and (max-width: 768px)") {
            self { width(90.percent) }
        }
    }

    val noteTitle by style {
        fontSize(18.px)
        fontWeight("bold")
        marginBottom(8.px)
    }

    val noteContent by style {
        fontSize(14.px)
        property("line-height", "1.5")
        marginBottom(12.px)
        color(rgb(60, 60, 60))
    }

    val noteDate by style {
        fontSize(12.px)
        color(rgb(120, 120, 120))
        textAlign("right")
    }

    // Note details
    val noteDetailContainer by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        alignItems(AlignItems.Center)
        padding(24.px)
        maxWidth(800.px)
        margin(0.px,)
    }

    val noteDetailCard by style {
        backgroundColor(Color.white)
        borderRadius(12.px)
        padding(32.px)
        width(100.percent)
        property("box-shadow", "0px 2px 8px rgba(0,0,0,0.1)")
        property("transition", "all 0.3s ease")

        hover {
            property("box-shadow", "0px 4px 12px rgba(0,0,0,0.15)")
        }
    }

    val noteDetailTitle by style {
        fontSize(24.px)
        fontWeight("bold")
        marginBottom(16.px)
        textAlign("center")
    }
    val addNoteButton by style {
        padding(12.px, 20.px)
        fontSize(16.px)
        borderRadius(8.px)
        border(0.px)
        backgroundColor(rgb(46, 204, 113)) // green tone
        color(Color.white)
        cursor("pointer")
        property("transition", "all 0.3s ease")

        hover {
            backgroundColor(rgb(39, 174, 96))
        }
    }

    val noteDetailContent by style {
        fontSize(16.px)
        property("line-height", "1.6")
        marginBottom(24.px)
        color(rgb(50,50,50))
    }

    val noteDetailDate by style {
        fontSize(14.px)
        color(rgb(130,130,130))
        textAlign("right")
        marginBottom(16.px)
    }

    // Back button
    val backButton by style {
        padding(12.px, 24.px)
        fontSize(16.px)
        borderRadius(8.px)
        border(0.px)
        backgroundColor(rgb(41,128,185))
        color(Color.white)
        cursor("pointer")
        property("transition", "all 0.3s ease")

        hover {
            backgroundColor(rgb(52,152,219))
        }
    }

    // Floating Add Button for creating a new note
    val floatingAddButton by style {
        position(Position.Fixed)
        bottom(24.px)
        right(24.px)
        width(60.px)
        height(60.px)
        borderRadius(50.percent)
        backgroundColor(rgb(41, 128, 185))
        color(Color.white)
        fontSize(32.px)
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        cursor("pointer")
        property("box-shadow", "0px 4px 12px rgba(0,0,0,0.2)")
        property("transition", "all 0.3s ease")

        hover {
            backgroundColor(rgb(52, 152, 219))
            property("box-shadow", "0px 6px 16px rgba(0,0,0,0.25)")
        }

        media("screen and (max-width: 768px)") {
            width(50.px)
            height(50.px)
            fontSize(28.px)
            bottom(16.px)
            right(16.px)
        }
    }
}
