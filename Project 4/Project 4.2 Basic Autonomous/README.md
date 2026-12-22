# Project 4.2 Basic Autonomous (Command Based)

In this project, you will make the romi move autonomously. You will make it move forward for 5 seconds.

You will be doing most of your code in the `RobotContainer.java`. You will want a command group that will make the robot start moving (look at some of the added methods/changes), then one to wait 5 seconds (wait Command), and then stop. 

## Try the command sequence

Select **Autonomous** in Sim GUI. The first command sets the forward arcade input to `0.5`, and the drivetrain applies that input every scheduler loop during the five-second wait. The sequence's cleanup clears the stored input and stops both motors when the wait ends or the sequence is canceled.

The headless simulation checked both sides of the five-second cutoff, early cancellation into Teleop and Disabled, and a fresh run after re-entry. Teleop is idle in this exercise.

## General Resources
Here is the documentation most relevant to helping you figure out how to do this:
- [Wait command and command compositions](https://docs.wpilib.org/en/stable/docs/software/commandbased/command-compositions.html)
- [FRC Example projects](https://docs.wpilib.org/en/stable/docs/software/examples-tutorials/wpilib-examples.html)
