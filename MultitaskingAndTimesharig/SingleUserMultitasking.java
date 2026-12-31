
public class SingleUserMultitasking {

    public static void main(String[] args) {

        Thread download = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Downloading file: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        Thread music = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Playing music: " + i);
                try {
                    Thread.sleep(700);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        Thread editor = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Editing document: " + i);
                try {
                    Thread.sleep(600);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        download.start();
        music.start();
        editor.start();
    }
}
