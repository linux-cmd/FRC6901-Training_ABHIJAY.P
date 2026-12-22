# Archived Project 1: Romi Drive (WPILib 2021)

This is the original Project 1 project, built with GradleRIO 2021.1.2 and Java 11. It is kept for historical reference and is not the version to use for the current course.

Use the [active Project 1 course](../../Project%201%20Basic%20Romi%20Drive-Imported/README.md), which matches the WPILib 2026 setup. The original instructions are preserved in [`README-legacy.md`](README-legacy.md), but some of their setup steps are outdated.

## Running the archived exercise

Use a Java 11 JDK and run `.\gradlew.bat clean build` from this folder. The project still uses Gradle 6.0.1 and GradleRIO 2021.1.2. The first build failed because the plugin portal no longer supplied Grgit 3.0.0. The archive now uses WPILib's Maven mirror for that dependency and WPILib's artifact download URL for the 2021 libraries.

The completed exercise uses `XboxController` on `Joystick[0]`. In Teleop, the left stick drives forward and backward and the right stick steers. WPILib 2021 expects clockwise steering to be positive. The desktop drivetrain also needs both simulated wheels to use positive voltage for forward motion, so this copy disables the old automatic right-side inversion in simulation.

The Java 11 build passed. A headless check with the 2021 libraries verified forward and reverse, both steering directions on the field, stopping when the sticks were released, and behavior on disconnect and mode changes. The archived test used simulated joystick input.
