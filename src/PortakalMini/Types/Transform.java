package src.PortakalMini.Types;

public class Transform {
    public Vector2 position = new Vector2();
    public Vector2 scale = new Vector2(1, 1);
    public float rotation = 0;

    public void translate(Vector2 delta) {
        position = position.add(delta);
    }
}