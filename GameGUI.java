import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GameGUI extends JPanel implements KeyListener, ActionListener {
    private int characterX = 250;  // Initial X position of the character
    private int characterY = 400;  // Initial Y position of the character
    private int characterWidth = 50;
    private int characterHeight = 50;
    private int characterSpeed = 10;

    private List<Rectangle> bullets;  // List to store the bullets
    private List<Enemy> enemies;  // List to store the enemies

    private int enemyWidth = 30;
    private int enemyHeight = 30;
    private int enemySpeed = 2;
    private int enemyHealth = 3;

    private int score = 0;

    private boolean gameOver = false;

    public GameGUI() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.WHITE);
        setFocusable(true);
        addKeyListener(this);

        bullets = new ArrayList<>();
        enemies = new ArrayList<>();

        Timer timer = new Timer(20, this);  // Timer with 20ms delay
        timer.start();

        spawnEnemies();
    }

    private void spawnEnemies() {
        Timer enemySpawnTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    int randomX = (int) (Math.random() * (getWidth() - enemyWidth));
                    Rectangle enemy = new Rectangle(randomX, -enemyHeight, enemyWidth, enemyHeight);
                    enemies.add(new Enemy(enemy, enemyHealth));
                }
            }
        });
        enemySpawnTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the character
        g.setColor(Color.PINK);
        g.fillRect(characterX, characterY, characterWidth, characterHeight);

        // Draw the bullets
        g.setColor(Color.YELLOW);
        for (Rectangle bullet : bullets) {
            g.fillRect(bullet.x, bullet.y, bullet.width, bullet.height);
        }

        // Draw the enemies
        g.setColor(Color.ORANGE);
        for (Enemy enemy : enemies) {
            g.fillRect(enemy.getRectangle().x, enemy.getRectangle().y, enemy.getRectangle().width,
                    enemy.getRectangle().height);
        }

        // Draw the score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Ariel", Font.BOLD, 16));
        g.drawString("Score: " + score, 10, 20);

        // Draw game over message
        if (gameOver) {
            g.setColor(Color.MAGENTA);
            g.setFont(new Font("Arial", Font.BOLD, 32));
            g.drawString("Game Over", getWidth() / 2 - 100, getHeight() / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            // Update character position
            updateCharacterPosition();

            // Update bullet positions
            updateBulletPositions();

            // Update enemy positions
            updateEnemyPositions();

            // Check for collisions
            checkCollisions();

            // Check game over condition
            checkGameOver();

            repaint();
        }
    }

    private void updateCharacterPosition() {
        // Move character based on arrow key input
        if (isKeyPressed(KeyEvent.VK_UP)) {
            characterY -= characterSpeed;
        } else if (isKeyPressed(KeyEvent.VK_DOWN)) {
            characterY += characterSpeed;
        } else if (isKeyPressed(KeyEvent.VK_LEFT)) {
            characterX -= characterSpeed;
        } else if (isKeyPressed(KeyEvent.VK_RIGHT)) {
            characterX += characterSpeed;
        }

        // Keep the character within the panel boundaries
        characterX = Math.max(0, Math.min(characterX, getWidth() - characterWidth));
        characterY = Math.max(0, Math.min(characterY, getHeight() - characterHeight));
    }

    private void updateBulletPositions() {
        // Update bullet positions
        Iterator<Rectangle> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Rectangle bullet = bulletIterator.next();
            bullet.y -= 5;  // Move bullet upwards

            // Remove bullets that go off the top of the panel
            if (bullet.y + bullet.height < 0) {
                bulletIterator.remove();
            }
        }
    }

    private void updateEnemyPositions() {
        // Update enemy positions
        Iterator<Enemy> enemyIterator = enemies.iterator();
        while (enemyIterator.hasNext()) {
            Enemy enemy = enemyIterator.next();
            enemy.getRectangle().y += enemySpeed;  // Move enemy downwards

            // Remove enemies that go off the bottom of the panel
            if (enemy.getRectangle().y > getHeight()) {
                enemyIterator.remove();
            }
        }
    }

    private void checkCollisions() {
        // Check for bullet-enemy collisions
        Iterator<Rectangle> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Rectangle bullet = bulletIterator.next();

            Iterator<Enemy> enemyIterator = enemies.iterator();
            while (enemyIterator.hasNext()) {
                Enemy enemy = enemyIterator.next();

                if (bullet.intersects(enemy.getRectangle())) {
                    enemy.takeDamage();
                    bulletIterator.remove();

                    if (enemy.isDestroyed()) {
                        enemyIterator.remove();
                        score++;
                    }
                }
            }
        }

        // Check for character-enemy collisions
        for (Enemy enemy : enemies) {
            if (enemy.getRectangle().intersects(characterX, characterY, characterWidth, characterHeight)) {
                gameOver = true;
            }
        }
    }

    private void checkGameOver() {
        if (gameOver) {
            enemies.clear();
            bullets.clear();
        }
    }

    private boolean isKeyPressed(int keyCode) {
        return keyPressedSet.contains(keyCode);
    }

    private final HashSet<Integer> keyPressedSet = new HashSet<>();

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        keyPressedSet.add(keyCode);

        if (keyCode == KeyEvent.VK_SPACE) {
            // Shoot a bullet
            Rectangle bullet = new Rectangle(characterX + characterWidth / 2 - 5, characterY, 10, 10);
            bullets.add(bullet);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        keyPressedSet.remove(keyCode);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Character Shooting Game");
        GameGUI panel = new GameGUI();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static class Enemy {
        private Rectangle rectangle;
        private int health;

        public Enemy(Rectangle rectangle, int health) {
            this.rectangle = rectangle;
            this.health = health;
        }

        public Rectangle getRectangle() {
            return rectangle;
        }

        public void takeDamage() {
            health--;
        }

        public boolean isDestroyed() {
            return health <= 0;
        }
    }
}
