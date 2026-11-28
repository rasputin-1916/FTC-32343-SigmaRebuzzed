package org.firstinspires.ftc.teamcode.Commands;

import org.firstinspires.ftc.robotcore.internal.system.CloseableOnFinalize;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;

public class AutoShoot {

    IncrementLift m_Lift;
    Shooter s_Shooter;
    private boolean isFinished;
    private int phase;
    private double timestamp;
    private double liftDistance;


    public AutoShoot(IncrementLift m_Lift, Shooter s_Shooter) {
        this.m_Lift = m_Lift;
        this.s_Shooter = s_Shooter;
    }

    public void init() {
        phase = 0;
    }

    public void run() {
        switch (phase) {
            case 0:
                isFinished = false;
                timestamp = System.currentTimeMillis();
                liftDistance = 0;
                if (s_Shooter.atSetpoint()) {
                    phase++;
                }
                break;
            case 1:
                liftDistance = (1 - (Constants.transferConstants.pollenSize * (5 - phase)));
                m_Lift.run(liftDistance);
                if (System.currentTimeMillis() > timestamp + 500 && s_Shooter.atSetpoint()) {
                    timestamp = System.currentTimeMillis();
                    phase++;
                    break;
                    }
                break;
            case 2:
                liftDistance = (1 - (Constants.transferConstants.pollenSize * (5 - phase)));
                m_Lift.run(liftDistance);
                if (System.currentTimeMillis() > timestamp + 500 && s_Shooter.atSetpoint()) {
                    timestamp = System.currentTimeMillis();
                    phase++;
                    break;
                }
            case 3:
                liftDistance = (1 - (Constants.transferConstants.pollenSize * (5 - phase)));
                m_Lift.run(liftDistance);
                if (System.currentTimeMillis() > timestamp + 500 && s_Shooter.atSetpoint()) {
                    timestamp = System.currentTimeMillis();
                    phase++;
                    break;
                }
                break;
            case 4:
                liftDistance = (1 - (Constants.transferConstants.pollenSize * (5 - phase)));
                m_Lift.run(liftDistance);
                if (System.currentTimeMillis() > timestamp + 500 && s_Shooter.atSetpoint()) {
                    timestamp = System.currentTimeMillis();
                    phase++;
                    break;
                }
                break;
            case 5:
                liftDistance = (1);
                m_Lift.run(liftDistance);
                if (System.currentTimeMillis() > timestamp + 500) {
                    timestamp = System.currentTimeMillis();
                    phase++;
                    break;
                }
                break;
            case 6:
                liftDistance = 0;
                m_Lift.run(liftDistance);
                isFinished = true;
                break;
        }
    }

    public boolean isFinished() {
        return isFinished;
    }

}
