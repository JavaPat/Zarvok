package ps.disergent.client;

import ps.disergent.client.interfaces.Widget;

public class BoxSpinner {

    private final int STARTING_POINT = 30735;
    private boolean shifting = false;
    private int shifted = 0;
    private int speed = 8;

    private int target;

    public void init(int winningIndex) {
        shifted = 0;
        shifting = true;
        speed = 8;
        target = winningIndex * 45;
        Widget rsInterface = Widget.widgets[STARTING_POINT + 60];
        rsInterface.childX[21] = 7;
        int x = 0;
        for (int i = 1; i < 21; i++) {
            rsInterface.childX[i] = x;
            x += 2880;
        }
    }

    public void shift() {
        if (!shifting) {
            return;
        }
        if (shifted >= target) {
            onFinish();
        }
        Widget rsInterface = Widget.widgets[STARTING_POINT + 60];
        for (int i = 1; i < 22; i++) {
            rsInterface.childX[i] -= speed;
        }
        shifted += speed;
        determineSpeed();
    }

    private void determineSpeed() {
        int percentage = getPercentage(shifted, target);
        if (percentage > 98) {
            speed = 1;
        } else if (percentage > 94) {
            speed = 2;
        } else if (percentage > 85) {
            speed = 3;
        } else if (percentage > 75) {
            speed = 5;
        } else if (percentage > 60) {
            speed = 10;
        } else if (percentage > 0) {
            speed = 15;
        }
    }

    private int getPercentage(int n, int total) {
        float proportion = ((float) n) / ((float) total);
        return (int) (proportion * 100f);
    }

    private void onFinish() {
        shifting = false;
        Client.stream.createFrame(239);
        Client.stream.writeWord(target / 45);
    }
}

