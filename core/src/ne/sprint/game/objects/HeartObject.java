package ne.sprint.game.objects;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class HeartObject {
    public int x, y, width, height;

    private Texture texture;

    public HeartObject(int x, int y, int width, int height, String texturePath) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        texture = new Texture(texturePath);
    }

    public void move() {
        y -= 100;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
    }

    public boolean overlaps(ShipObject ship) {
        Rectangle heartRect = new Rectangle(x, y, width, height);
        Rectangle shipRect = new Rectangle(
                ship.getX() - ship.width / 2f,
                ship.getY() - ship.height / 2f,
                ship.width,
                ship.height
        );
        return heartRect.overlaps(shipRect);
    }

    public boolean isInFrame() {
        return y + height > 0;
    }

    public void dispose() {
        texture.dispose();
    }
}