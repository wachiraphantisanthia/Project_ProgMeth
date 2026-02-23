package app;

import game.GameEngine;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class GameScene {

    private Timeline timeline;
    private Timeline countdownTimeline;

    private int timeLeft;
    private boolean isPaused = false;

    public VBox menu() {

        Label title = new Label("🏋 FitQuest PRO");
        title.setFont(new Font(32));

        Button start = new Button("Start Workout");
        start.setFont(new Font(18));
        start.setOnAction(e -> SceneManager.showGame());

        Button exit = new Button("Exit");
        exit.setFont(new Font(18));
        exit.setOnAction(e -> System.exit(0));

        VBox root = new VBox(30, title, start, exit);
        root.setAlignment(Pos.CENTER);
        return root;
    }

    public VBox game() {

        GameEngine engine = new GameEngine();

        Label title = new Label("🔥 Workout Now!");
        title.setFont(new Font(26));

        Label exerciseLabel = new Label();
        Label timeLabel = new Label();
        Label scoreLabel = new Label("⭐ Score: 0");
        Label levelLabel = new Label("🏆 Level: 1");
        Label comboLabel = new Label("🔥 Combo: x0");
        Label calorieLabel = new Label("🔥 Calories: 0 kcal");

        ProgressBar bar = new ProgressBar(1);
        bar.setPrefWidth(300);

        ImageView imageView = new ImageView();
        imageView.setFitWidth(260);
        imageView.setFitHeight(260);

        Button startBtn = new Button("▶ Start");
        Button stopBtn = new Button("⏸ Pause");
        Button resumeBtn = new Button("⏯ Resume");
        Button backBtn = new Button("⬅ Back");

        startBtn.setFont(new Font(16));
        stopBtn.setFont(new Font(16));
        resumeBtn.setFont(new Font(16));
        backBtn.setFont(new Font(16));

        startBtn.setOnAction(e -> countdown(engine, exerciseLabel, timeLabel,
                scoreLabel, levelLabel, comboLabel, calorieLabel, bar, imageView));

        stopBtn.setOnAction(e -> {
            if (timeline != null) {
                timeline.pause();
                isPaused = true;
                timeLabel.setText("⏸ Paused");
            }
        });

        resumeBtn.setOnAction(e -> {
            if (timeline != null && isPaused) {
                timeline.play();
                isPaused = false;
            }
        });

        backBtn.setOnAction(e -> {
            if (timeline != null) timeline.stop();
            SceneManager.showMenu();
        });

        HBox controls = new HBox(12, startBtn, stopBtn, resumeBtn, backBtn);
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(12,
                title,
                exerciseLabel,
                imageView,
                timeLabel,
                bar,
                scoreLabel,
                levelLabel,
                comboLabel,
                calorieLabel,
                controls
        );

        root.setAlignment(Pos.CENTER);
        return root;
    }

    // ⏱ Countdown 3 2 1 + Sound
    private void countdown(GameEngine engine,
                           Label exLabel,
                           Label timeLabel,
                           Label scoreLabel,
                           Label levelLabel,
                           Label comboLabel,
                           Label calorieLabel,
                           ProgressBar bar,
                           ImageView imageView) {

        if (timeline != null) timeline.stop();

        final int[] count = {3};
        playBeep();

        countdownTimeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeLabel.setText("Starting in: " + count[0]);
            playBeep();
            count[0]--;

            if (count[0] < 0) {
                countdownTimeline.stop();
                startExercise(engine, exLabel, timeLabel, scoreLabel,
                        levelLabel, comboLabel, calorieLabel, bar, imageView);
            }
        }));

        countdownTimeline.setCycleCount(4);
        countdownTimeline.play();
    }

    private void startExercise(GameEngine engine,
                               Label exLabel,
                               Label timeLabel,
                               Label scoreLabel,
                               Label levelLabel,
                               Label comboLabel,
                               Label calorieLabel,
                               ProgressBar bar,
                               ImageView imageView) {

        update(engine, exLabel, imageView);

        timeLeft = engine.getTimeLimit();
        bar.setProgress(1);

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {

            timeLeft--;
            timeLabel.setText("⏱ Time: " + timeLeft);
            bar.setProgress((double) timeLeft / engine.getTimeLimit());

            if (timeLeft <= 0) {
                playBeep();
                engine.doExercise(engine.getTimeLimit());

                scoreLabel.setText("⭐ Score: " + engine.getScore());
                levelLabel.setText("🏆 Level: " + engine.getLevel());
                comboLabel.setText("🔥 Combo: x" + engine.getCombo());
                calorieLabel.setText("🔥 Calories: " +
                        String.format("%.2f", engine.getCalories()) + " kcal");

                // ตรวจว่าครบทุกท่าหรือยัง
                if (engine.isFinished()) {
                    timeline.stop();
                    timeLabel.setText("🎉 SUCCESS!");
                    return;
                }

                update(engine, exLabel, imageView);
                timeLeft = engine.getTimeLimit();
                bar.setProgress(1);
            }
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void update(GameEngine engine, Label label, ImageView imageView) {

        String ex = engine.getCurrentExercise();
        label.setText("🏋 Exercise: " + ex);

        // normalize ชื่อท่าให้เป็นมาตรฐาน
        String key = ex.toLowerCase()
                .replace(" ", "")
                .replace("-", "");

        String fileName = "";

        switch (key) {
            case "jumpingjacks":
                fileName = "jumpingjack.gif";
                break;
            case "pushups":
                fileName = "push-up.gif";
                break;
            case "situps":
                fileName = "SitUp.gif";
                break;
            case "squats":
                fileName = "squat.gif";
                break;
            case "highknees":
                fileName = "HighKnees.gif";
                break;
            case "plank":
                fileName = "Plank.gif";
                break;
            case "mountainclimbers":
                fileName = "MountainClimber.gif";
                break;
            default:
                System.out.println("❌ Unknown exercise key: " + key);
                return;
        }

        try {
            var url = getClass().getResource("/image/" + fileName);

            if (url == null) {
                System.out.println("❌ Image not found: /image/" + fileName);
                return;
            }

            imageView.setImage(new Image(url.toExternalForm()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // 🔊 Sound Effect
    private void playBeep() {
        try {
            AudioClip clip = new AudioClip(getClass()
                    .getResource("/sound/beep.mp3").toExternalForm());
            clip.play();
        } catch (Exception e) {
            System.out.println("Sound missing");
        }
    }
}