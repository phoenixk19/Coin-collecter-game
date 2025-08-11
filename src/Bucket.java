import java.awt.*;

public class Bucket {
    int x, y, speed;
    Image image;

    public Bucket(int x, int y, int speed, Image image) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.image = image;
    }

    public void moveLeft() {
        x -= speed;
        if (x < 0) x = 0;
    }

    public void moveRight(int screenWidth) {
        x += speed;
        if (x + image.getWidth(null) > screenWidth) {
            x = screenWidth - image.getWidth(null);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, image.getWidth(null), image.getHeight(null));
    }
}
