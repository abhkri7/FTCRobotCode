package org.firstinspires.ftc.teamcode.backend.wrappers;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotBase;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;

import java.util.ArrayList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoublePredicate;
import java.util.function.DoubleSupplier;

public class Gamepad extends Subsystem {
    private Consumer<Gamepad> responseDefiner;

    private final ArrayList<BooleanSupplier> voidTriggers = new ArrayList<>();
    private final ArrayList<CommandSupplier> voidBinds = new ArrayList<>();

    private final ArrayList<DoublePredicate> doubleVerifiers = new ArrayList<>();
    private final ArrayList<DoubleSupplier> doubleSuppliers = new ArrayList<>();
    private final ArrayList<CommandSupplier> doubleBinds = new ArrayList<>();

    public final com.qualcomm.robotcore.hardware.Gamepad gamepad;
    public final byte id;

    // Analog Value Lambdas
    public final DoubleSupplier LEFT_STICK_X,
            LEFT_STICK_Y,
            RIGHT_STICK_X,
            RIGHT_STICK_Y,
            LEFT_TRIGGER,
            RIGHT_TRIGGER,
            TOUCHPAD_FINGER_1_X,
            TOUCHPAD_FINGER_1_Y,
            TOUCHPAD_FINGER_2_X,
            TOUCHPAD_FINGER_2_Y;

    // Boolean Value Lambdas
    public final BooleanSupplier DPAD_UP,
            DPAD_DOWN,
            DPAD_LEFT,
            DPAD_RIGHT,
            A,
            B,
            X,
            Y,
            GUIDE,
            START,
            BACK,
            LEFT_BUMPER,
            RIGHT_BUMPER,
            LEFT_STICK_BUTTON,
            RIGHT_STICK_BUTTON,
            CIRCLE,
            CROSS,
            TRIANGLE,
            SQUARE,
            SHARE,
            OPTIONS,
            TOUCHPAD,
            TOUCHPAD_FINGER_1,
            TOUCHPAD_FINGER_2;

    public Gamepad(RobotOpMode<? extends RobotBase> opMode, com.qualcomm.robotcore.hardware.Gamepad gamepad){
        this.gamepad = gamepad;
        this.id = gamepad.getUser().id;

        // Define lambdas with reference to this gamepad
        LEFT_STICK_X = () -> gamepad.left_stick_x; // Gamepad values are volatile, so lambdas will update!
        LEFT_STICK_Y = () -> gamepad.left_stick_y;
        RIGHT_STICK_X = () -> gamepad.right_stick_x;
        RIGHT_STICK_Y = () -> gamepad.right_stick_y;
        LEFT_TRIGGER = () -> gamepad.left_trigger;
        RIGHT_TRIGGER = () -> gamepad.right_trigger;
        TOUCHPAD_FINGER_1_X = () -> gamepad.touchpad_finger_1_x;
        TOUCHPAD_FINGER_1_Y = () -> gamepad.touchpad_finger_1_y;
        TOUCHPAD_FINGER_2_X = () -> gamepad.touchpad_finger_2_x;
        TOUCHPAD_FINGER_2_Y = () -> gamepad.touchpad_finger_2_y;

        DPAD_UP = () -> gamepad.dpad_up;
        DPAD_DOWN = () -> gamepad.dpad_down;
        DPAD_LEFT = () -> gamepad.dpad_left;
        DPAD_RIGHT = () -> gamepad.dpad_right;
        A = () -> gamepad.a;
        B = () -> gamepad.b;
        X = () -> gamepad.x;
        Y = () -> gamepad.y;
        GUIDE = () -> gamepad.guide;
        START = () -> gamepad.start;
        BACK = () -> gamepad.back;
        LEFT_BUMPER = () -> gamepad.left_bumper;
        RIGHT_BUMPER = () -> gamepad.right_bumper;
        LEFT_STICK_BUTTON = () -> gamepad.left_stick_button;
        RIGHT_STICK_BUTTON = () -> gamepad.right_stick_button;
        CIRCLE = () -> gamepad.circle;
        CROSS = () -> gamepad.cross;
        TRIANGLE = () -> gamepad.triangle;
        SQUARE = () -> gamepad.square;
        SHARE = () -> gamepad.share;
        OPTIONS = () -> gamepad.options;
        TOUCHPAD = () -> gamepad.touchpad;
        TOUCHPAD_FINGER_1 = () -> gamepad.touchpad_finger_1;
        TOUCHPAD_FINGER_2 = () -> gamepad.touchpad_finger_2;

    }

    public void initialize(RobotOpMode<? extends RobotBase> opMode){
        state = SystemState.ACTIVATED;
        this.responseDefiner.accept(this);

        // Saving Resources since Lists are Finished
        this.voidTriggers.trimToSize();
        this.voidBinds.trimToSize();

        this.doubleVerifiers.trimToSize();
        this.doubleSuppliers.trimToSize();
        this.doubleBinds.trimToSize();
    }

    // Define Configuration Tuner
    public void defineTuner(Consumer<Gamepad> tuner){
        this.responseDefiner = tuner;
    }

    // Define Connections
    public void defineConnection(BooleanSupplier trigger, Command bind){
        this.voidTriggers.add(trigger);
        this.voidBinds.add(() -> bind);
    }
    public void defineConnection(BooleanSupplier trigger, CommandSupplier bind){
        this.voidTriggers.add(trigger);
        this.voidBinds.add(bind);
    }

    public void defineConnection(DoubleSupplier supplier, DoublePredicate comparator, Command bind){
        this.doubleSuppliers.add(supplier);
        this.doubleVerifiers.add(comparator);
        this.doubleBinds.add(() -> bind);
    }
    public void defineConnection(DoubleSupplier supplier, DoublePredicate comparator, CommandSupplier bind){
        this.doubleSuppliers.add(supplier);
        this.doubleVerifiers.add(comparator);
        this.doubleBinds.add(bind);
    }

    // Tick Gamepad
    public void tick(){
        for (int i = 0; i < voidTriggers.size(); i++){
            if (voidTriggers.get(i).getAsBoolean()){
                Scheduler.schedule(voidBinds.get(i).generate());
            }
        }
        for (int i = 0; i < doubleVerifiers.size(); i++){
            if (doubleVerifiers.get(i).test(doubleSuppliers.get(i).getAsDouble())){
                Scheduler.schedule(doubleBinds.get(i).generate());
            }
        }
    }

    public SystemState getStatus() {
        return state;
    }
}
