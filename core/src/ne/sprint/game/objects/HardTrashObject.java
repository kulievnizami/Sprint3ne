package ne.sprint.game.objects;


import com.badlogic.gdx.physics.box2d.World;


public class HardTrashObject extends TrashObject {
    public HardTrashObject(int width, int height, String texturePath, World world) {
        super(width, height, texturePath, world);
        livesLeft = 2;

        body.setLinearVelocity(0, -100);
    }
}