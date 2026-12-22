# Project 4.1 Basic Autonomous (Non-Commandbased)

In this project, you will make the romi move autonomously. You will make it move forward for 5 seconds.

You will be doing most of your code in the `autonomousPeriodic` method of `Robot.java`. You will probably want a variable that will help keep track of the time in some way.

## Try the timed routine

In Sim GUI, select **Autonomous** and watch the PWM outputs or the Field view. The timer restarts every time Autonomous begins. `autonomousPeriodic()` sends a forward arcade input of `0.5` for five seconds and then sends zero. Switching modes early stops the drivetrain immediately.

The headless simulation verified both motors were active shortly before five seconds and off shortly after, and checked cancellation and re-entry. Teleop is idle in this exercise.

## General Resources
Here is the documentation most relevant to helping you figure out how to do this:
- [Timer Docs](https://first.wpi.edu/wpilib/allwpilib/docs/release/java/edu/wpi/first/wpilibj/Timer.html)
- [FRC Example projects](https://docs.wpilib.org/en/stable/docs/software/examples-tutorials/wpilib-examples.html)
