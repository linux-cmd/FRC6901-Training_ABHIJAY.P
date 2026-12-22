# Project 5 - Closed Loop Control

## Context
Now that you've gotten familiar with programming robots, we'll look into programming them to move accurately and autonomously based off of sensor input (closed loop control). We'll learn about a very foundational and commonly used technique called [PID or Proportional, Integral, Derivative](https://en.wikipedia.org/wiki/PID_controller). To learn more and understand PID and the logic behind it look at the resource videos below.

## Videos
- [6901 Basic Controls Video](https://youtu.be/cJW8OJNd2R4?t=644) (start at 10:44). This starts off at the Bang Bang controller (a more basic type of controller) to contextualize what PID control improves over it. This explains it in an FRC context.
- [PID Control Video](https://youtu.be/UR0hOmjaHp0). This provides a broader and more general definition of PID.
- [PID Examples Video](https://www.youtube.com/watch?v=XfAt6hNV8XM&ab_channel=BrianDouglas). This explains PID with the example of a car.


## Useful Hints
You'll be taking advantage of the [PID Command](https://docs.wpilib.org/en/stable/docs/software/commandbased/pid-subsystems-commands.html#pidcommand) to implement this. Do note the following terminology used for the PIDCommand parameters:

- DoubleSupplier: A function that returns a double
- DoubleConsumer: A function that takes in a double
Hint: You can use `::` to return a object's function. For example `m_romiDrivetrain::arcadeDrive` returns the `arcadeDrive` function of the romi drivetrain.

### Tuning The Loop
You'll have to find PID, PD, or P constants that will create accurate control (can set terms you're not using to zero). You will have to use trial and error to find the ideal constants. For example for a PD controller you can:
1. Keep increasing the P constant until there's no steady state error.
2. Start increasing the D constant until there's no more overshoot.  

## Try the distance routine

Open Sim GUI, watch **Field** and the dashboard value named **Distance**, and select **Autonomous**. The robot resets the encoders at the start of Autonomous. The command then uses the average of their readings to drive 36 inches. The motor output is limited to 55%. To finish, the position error must be less than 1 inch and the robot must be moving slower than 3 inches per second. The command stops the motors on completion, interruption, or a five-second timeout.

I compared proportional-only runs with two derivative gains in the desktop model. With `P = 0.05` alone, the Romi reached 40.84 inches before correcting back toward the target. With `P = 0.05` and `D = 0.003`, the peak and settled readings were both between 36.56 and 36.57 inches. The integral gain is zero. These are simulator gains. A physical Romi needs its own tuning and distance checks.

The starter asks for `PIDCommand`. It still works in this pinned WPILib release and is deprecated for removal. The loop uses linear motor input so small corrections survive the stick shaping used in the earlier projects.

## Links
- [PID Control in WPILib](https://docs.wpilib.org/en/stable/docs/software/commandbased/pid-subsystems-commands.html): Contains information on the PID API that is available.
- [Gyro PID Example](https://github.com/wpilibsuite/allwpilib/tree/main/wpilibjExamples/src/main/java/edu/wpi/first/wpilibj/examples/gyrodrivecommands): Setups up a Gyro based PID controller.
