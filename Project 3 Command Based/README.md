# Project 3 - Command Based

[Command Based Programming](https://docs.wpilib.org/en/stable/docs/software/commandbased/what-is-command-based.html) is what we'll be implementing throughout the year.

To get practice, you will be implementing the code you wrote in Project 2 and adapting it to Command Based programming. Ideally, you won't have the Xbox Controller or RomiDrivetrain (or much outside of the default code) in your `Robot.java` file but rather in the `RobotContainer.java` file. You will have to read some of the documentation and/or examples below to understand how the new program will differ from the old one.

## Try the finished drive

Use the same [controls and speed modes as Project 2](../Project%202%20Basic%20State%20Machine/README.md#try-the-finished-drive). `RobotContainer` assigns a default command to the drivetrain. The scheduler runs that command to read the sticks during Teleop, and each button schedules a short command that changes the speed mode. Since the button commands only change the cap, the default drive command keeps running through a mode change.

The headless simulation reproduced Project 2's input and speed-mode checks and verified that the simulated field followed the wheel outputs.

## Links
- [ArmBot Example](https://github.com/wpilibsuite/allwpilib/tree/main/wpilibjExamples/src/main/java/edu/wpi/first/wpilibj/examples/armbot): Contains the logic and code needed to complete this.
- [Official Documentation](https://docs.wpilib.org/en/stable/docs/software/commandbased/structuring-command-based-project.html): Explains more abotu the logic, reasoning, and setup of the command based paradigm.
