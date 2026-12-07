package org.firstinspires.ftc.teamcode.biobuzz.commands;

import org.firstinspires.ftc.teamcode.biobuzz.subsystems.Intake;
import io.github.kleongf.cubelib.fsm.State;
import io.github.kleongf.cubelib.fsm.StateMachine;
import io.github.kleongf.cubelib.robot.Command;

public class IntakeCommand extends Command {
    public IntakeCommand(Intake intake) {
        super(new StateMachine(
                new State()
                        .onEnter(intake::intakeOn)
                        .maxTime(100)
        ), intake);
    }
}
