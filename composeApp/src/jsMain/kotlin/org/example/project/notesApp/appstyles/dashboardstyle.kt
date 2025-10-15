package org.example.project.notesApp.appstyles

import org.jetbrains.compose.web.ExperimentalComposeWebApi
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.css.keywords.auto

object DashboardStylesheet : StyleSheet() {

    val dashboardRoot by style {
        display(DisplayStyle.Flex)
        minHeight(100.vh)
        backgroundColor(Color("#f5f7fa")) // very light background
        fontFamily("Inter", "system-ui", "Roboto", "sans-serif")
        property("transition", "all 0.3s ease")
        media(mediaMaxWidth(900.px)) {
            self style {
                flexDirection(FlexDirection.Column)
            }
        }
    }
    val modalOverlay by style {
        position(Position.Fixed)
        top(0.px)
        left(0.px)
        right(0.px)
        bottom(0.px)
        property("background-color", "rgba(0, 0, 0, 0.4)") // semi-transparent dark overlay
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        property("backdrop-filter", "blur(4px)")
        property("transition", "opacity 0.3s ease")
    }

    val modal by style {
        width(100.percent)
        maxWidth(580.px)
        property("background", "linear-gradient(135deg, #ffffff, #f9fafb)") // light gradient
        padding(24.px)
        borderRadius(16.px)
        property("box-shadow", "0 10px 30px rgba(0,0,0,0.15)")
        property("transition", "transform 0.3s ease, opacity 0.3s ease")
        property("transform", "translateY(-20px)") // slide-in effect
    }
    @OptIn(ExperimentalComposeWebApi::class)
    val sidebar by style {
        width(260.px)
        background("linear-gradient(145deg, #e0e7ff, #f0f4ff)")
        padding(16.px)
        borderRadius(16.px)
        color(Color("#1e293b"))
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        justifyContent(JustifyContent.FlexStart) // changed
        property("box-shadow", "0 8px 20px rgba(0,0,0,0.08)")
        property("transition", "transform 0.4s cubic-bezier(0.77,0,0.175,1), box-shadow 0.3s ease")

        media(mediaMaxWidth(900.px)) {
            self style {
                position(Position.Fixed)
                top(0.px)
                left(0.px)
                height(100.vh)
                transform { translateX((-110).percent) }
                property("z-index", "20")
            }
        }
    }

    val sidebarFooter by style {
        property("margin-top", "auto")
        fontSize(14.px)
        color(Color("#1e293b"))
    }




    @OptIn(ExperimentalComposeWebApi::class)
    val sidebarOpen by style {
        media(mediaMaxWidth(900.px)) {
            self style {
                transform { translateX(0.percent) }
                property("box-shadow", "4px 0 15px rgba(0,0,0,0.15)")
            }
        }
    }

    val brand by style {
        fontWeight(700)
        fontSize(22.px)
        marginBottom(24.px)
        color(Color("#1e293b"))
    }

    val menu by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(10.px)
    }

    val menuItem by style {
        padding(12.px, 16.px)
        borderRadius(12.px)
        color(Color("#1e293b"))
        backgroundColor(Color.transparent)
        cursor("pointer")
        property("transition", "all 0.3s ease")
        self + hover style {
            backgroundColor(Color("#dbeafe"))
            color(Color("#312e81"))
            property("transform", "scale(1.05)")
        }
    }

    val menuItemActive by style {
        padding(12.px, 16.px)
        borderRadius(12.px)
        color(Color("#1e293b"))
        backgroundColor(Color.greenyellow)
        cursor("pointer")
        property("transition", "all 0.3s ease")
        self + hover style {
            backgroundColor(Color("#dbeafe"))
            color(Color("#312e81"))
            property("transform", "scale(1.05)")
        }
    }



    val logoutButton by style {
        padding(10.px, 14.px)
        borderRadius(12.px)
        background("linear-gradient(135deg, #fca5a5, #f87171)")
        color(Color.white)
        border(0.px)
        cursor("pointer")
        property("transition", "all 0.3s ease")
        self + hover style {
            property("filter", "brightness(1.1)")
        }
    }

    val main by style {
        flex(1)
        padding(24.px)
        media(mediaMaxWidth(900.px)) {
            self style {
                padding(16.px)
                marginTop(0.px) // leave space for top menu when sidebar collapsed
            }
        }
    }

    val cards by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(auto-fit, minmax(180px, 1fr))")
        gap(16.px)
        marginBottom(18.px)
    }

    val card by style {
        background("linear-gradient(135deg, #a5f3fc, #38bdf8)")
        padding(16.px)
        borderRadius(16.px)
        color(Color("#1e293b"))
        property("box-shadow", "0 4px 12px rgba(0,0,0,0.08)")
        property("transition", "all 0.3s ease")
        self + hover style {
            property("transform", "translateY(-4px)")
        }
    }

    val notesGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(auto-fit, minmax(250px, 1fr))")
        gap(16.px)
        marginTop(12.px)
    }

    val noteCard by style {
        background("linear-gradient(135deg, #c7d2fe, #a5b4fc)")
        padding(14.px)
        borderRadius(16.px)
        color(Color("#1e293b"))
        property("box-shadow", "0 2px 6px rgba(0,0,0,0.08)")
        property("transition", "all 0.3s ease")
        self + hover style {
            property("transform", "translateY(-2px)")
        }
    }

    val fab by style {
        position(Position.Fixed)
        right(22.px)
        bottom(22.px)
        width(56.px)
        height(56.px)
        borderRadius(50.percent)
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        fontSize(24.px)
        background("linear-gradient(135deg, #fcd34d, #fbbf24)") // bright yellow
        color(Color("#1e293b"))
        border(0.px)
        property("box-shadow", "0 4px 12px rgba(251,191,36,0.4)")
        cursor("pointer")
        property("transition", "all 0.3s ease")
        self + hover style {
            property("transform", "scale(1.1)")
        }
    }

    val sectionTitle by style {
        fontSize(20.px)
        fontWeight(700)
        color(Color("#1e293b"))
        marginTop(24.px)
        marginBottom(12.px)
        property("text-shadow", "1px 1px 2px rgba(0,0,0,0.1)")
    }

    val topbar by style {
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.SpaceBetween)
        alignItems(AlignItems.Center)
        marginBottom(20.px)
        background("linear-gradient(135deg, #93c5fd, #60a5fa)")
        padding(12.px, 20.px)
        borderRadius(16.px)
        color(Color("#1e293b"))
        property("box-shadow", "0 4px 12px rgba(0,0,0,0.08)")
        property("transition", "all 0.3s ease")
    }
    val cardTitle by style {
        fontWeight(700)
        fontSize(18.px)
        property("color", "#ffffff") // light text for gradient cards
        property("text-shadow", "1px 1px 3px rgba(0,0,0,0.2)") // subtle shadow
        marginBottom(8.px)
        property("transition", "all 0.3s ease") // smooth hover transitions
    }

    val cardSubtitle by style {
        fontSize(14.px)
        property("color", "rgba(255, 255, 255, 0.85)") // semi-transparent light text
        property("text-shadow", "1px 1px 2px rgba(0,0,0,0.15)")
        marginTop(4.px)
        property("transition", "all 0.3s ease")
    }
    val saveButton by style {
        padding(10.px, 16.px)
        borderRadius(12.px) // smooth curves
        background("linear-gradient(135deg, #4f46e5, #6366f1)") // modern gradient
        property("color", "#ffffff") // light text
        border(0.px)
        cursor("pointer")
        property("box-shadow", "0 4px 12px rgba(79, 70, 229, 0.3)")
        property("transition", "all 0.3s ease")
        self + hover style {
            property("filter", "brightness(1.15)")
            property("box-shadow", "0 6px 16px rgba(79, 70, 229, 0.35)")
        }
    }

    val cancelButton by style {
        padding(10.px, 16.px)
        borderRadius(12.px)
        background("linear-gradient(135deg, #f87171, #fb7185)") // soft red gradient
        property("color", "#ffffff")
        border(0.px)
        cursor("pointer")
        property("box-shadow", "0 3px 10px rgba(248, 113, 113, 0.3)")
        property("transition", "all 0.3s ease")
        self + hover style {
            property("filter", "brightness(1.15)")
            property("box-shadow", "0 5px 14px rgba(248, 113, 113, 0.35)")
        }
    }

    val modalInput by style {
        width(100.percent)
        padding(12.px)
        borderRadius(10.px)
        border(0.px)
        backgroundColor(Color("#f3f4f6")) // light input background
        property("color", "#1e293b") // dark text
        property("box-shadow", "inset 0 2px 4px rgba(0,0,0,0.08)")
        marginTop(10.px)
        fontSize(15.px)
        property("transition", "all 0.3s ease")
        self + focus style {
            property("box-shadow", "0 0 0 3px rgba(99, 102, 241, 0.3)")
            property("outline", "none")
        }
    }

    val modalActions by style {
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.FlexEnd)
        gap(10.px)
        marginTop(16.px)
        property("transition", "all 0.3s ease")
    }

}
