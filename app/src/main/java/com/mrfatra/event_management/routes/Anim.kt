package com.mrfatra.event_management.routes

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavBackStackEntry

private const val NAV_ANIM_DURATION = 400

fun AnimatedContentTransitionScope<NavBackStackEntry>.enterSlide() =
    slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Left,
        animationSpec = tween(NAV_ANIM_DURATION)
    )

fun AnimatedContentTransitionScope<NavBackStackEntry>.exitSlide() =
    slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Left,
        animationSpec = tween(NAV_ANIM_DURATION)
    )

fun AnimatedContentTransitionScope<NavBackStackEntry>.popEnterSlide() =
    slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = tween(NAV_ANIM_DURATION)
    )

fun AnimatedContentTransitionScope<NavBackStackEntry>.popExitSlide() =
    slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = tween(NAV_ANIM_DURATION)
    )
