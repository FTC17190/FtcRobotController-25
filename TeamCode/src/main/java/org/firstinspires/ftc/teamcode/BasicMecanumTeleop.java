package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class BasicMecanumTeleop extends OpMode {
    private DcMotor FrontLeftDrive = null;
    private DcMotor BackLeftDrive = null;
    private DcMotor FrontRightDrive = null;
    private DcMotor BackRightDrive = null;
    double y;
    double x;
    double rx;
    double denominator;
    double FrontLeftPower;
    double BackLeftPower;
    double FrontRightPower;
    double BackRightPower;


    @Override
    public void init() {
        FrontLeftDrive = hardwareMap.get(DcMotor.class, "FrontLeftDrive");
        BackLeftDrive = hardwareMap.get(DcMotor.class, "BackLeftDrive");
        FrontRightDrive = hardwareMap.get(DcMotor.class, "FrontRightDrive");
        BackRightDrive = hardwareMap.get(DcMotor.class, "BackRightDrive");

        FrontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        BackLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        FrontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        BackRightDrive.setDirection(DcMotor.Direction.REVERSE);
    }

    @Override
    public void loop() {
        y = -gamepad1.left_stick_y;
        x = gamepad1.left_stick_x * 1.1;
        rx = gamepad1.right_stick_x;

        denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        FrontLeftPower = (y - x - rx) / denominator;
        BackLeftPower = (y + x - rx) / denominator;
        FrontRightPower = (y + x + rx) / denominator;
        BackRightPower = (y - x + rx) / denominator;

        telemetry.addData("FrontLeftPower", FrontLeftPower);
        telemetry.addData("BackLeftPower", BackLeftPower);
        telemetry.addData("FrontRightPower", FrontRightPower);
        telemetry.addData("BackRightPower", BackRightPower);

        telemetry.addData("left_stick_y", gamepad1.left_stick_y);
        telemetry.addData("left_stick_x", gamepad1.left_stick_x);
        telemetry.addData("right_stick_x", gamepad1.right_stick_x);

        FrontLeftDrive.setPower(FrontLeftPower);
        BackLeftDrive.setPower(BackLeftPower);
        FrontRightDrive.setPower(FrontRightPower);
        BackRightDrive.setPower(BackRightPower);

        telemetry.update();
    }
}
