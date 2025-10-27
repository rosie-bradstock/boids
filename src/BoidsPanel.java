import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BoidsPanel extends JPanel {
    public ArrayList<Boid> boids;
    Timer boidsAddTimer;

    public Vector2D cohesion(Boid currentBoid) {
        Vector2D cohesion = new Vector2D();
        int neighbors = 0;

        for (Boid b : boids) {
            if (b != currentBoid) {
                double dx = b.getPosition().x - currentBoid.getPosition().x;
                double dy = b.getPosition().y - currentBoid.getPosition().y;

                // Wrap around horizontally
                if (dx > Constants.WIDTH / 2) dx -= Constants.WIDTH;
                if (dx < -Constants.WIDTH / 2) dx += Constants.WIDTH;

                // Wrap around vertically
                if (dy > Constants.HEIGHT / 2) dy -= Constants.HEIGHT;
                if (dy < -Constants.HEIGHT / 2) dy += Constants.HEIGHT;

                double dist = Math.sqrt(dx * dx + dy * dy);
                if (dist < Constants.NEIGHBOR_RADIUS) {
                    cohesion = cohesion.add(new Vector2D(dx, dy));
                    neighbors++;
                }
            }
        }

        if (neighbors > 0) {
            cohesion = cohesion.scale(1.0 / neighbors);
            cohesion = cohesion.scale(Constants.COHESIONFACTOR);
        }

        return cohesion;
    }

    public Vector2D separation(Boid currentBoid) {
        Vector2D separationForce = new Vector2D();

        for (Boid b : boids) {
            if (b != currentBoid) {
                double dx = currentBoid.getPosition().x - b.getPosition().x;
                double dy = currentBoid.getPosition().y - b.getPosition().y;

                // Wrap around horizontally
                if (dx > Constants.WIDTH / 2) dx -= Constants.WIDTH;
                if (dx < -Constants.WIDTH / 2) dx += Constants.WIDTH;

                // Wrap around vertically
                if (dy > Constants.HEIGHT / 2) dy -= Constants.HEIGHT;
                if (dy < -Constants.HEIGHT / 2) dy += Constants.HEIGHT;

                double dist = Math.sqrt(dx * dx + dy * dy);
                if (dist > 0 && dist < Constants.NEIGHBOR_RADIUS) {
                    Vector2D diff = new Vector2D(dx, dy);
                    if (dist < Constants.COLLISION_RADIUS) {
                        separationForce = separationForce.add(
                            diff.scale((Constants.COLLISION_RADIUS - dist) / (dist * Constants.COLLISION_RADIUS))
                        );
                    } else {
                        separationForce = separationForce.add(diff.scale(1.0 / (dist * dist)));
                    }
                }
            }
        }

        return separationForce.scale(Constants.SEPARATIONFACTOR);
    }

public Vector2D alignment(Boid currentBoid) {
    Vector2D alignment = new Vector2D();
    int neighbors = 0;

    for (Boid b : boids) {
        if (b != currentBoid) {
            double dx = b.getPosition().x - currentBoid.getPosition().x;
            double dy = b.getPosition().y - currentBoid.getPosition().y;

            // Wrap around horizontally
            if (dx > Constants.WIDTH / 2) dx -= Constants.WIDTH;
            if (dx < -Constants.WIDTH / 2) dx += Constants.WIDTH;

            // Wrap around vertically
            if (dy > Constants.HEIGHT / 2) dy -= Constants.HEIGHT;
            if (dy < -Constants.HEIGHT / 2) dy += Constants.HEIGHT;

            double dist = Math.sqrt(dx * dx + dy * dy);
            if (dist < Constants.NEIGHBOR_RADIUS) {
                alignment = alignment.add(b.getVelocity());
                neighbors++;
            }
        }
    }

    if (neighbors > 0) {
        alignment = alignment.scale(1.0 / neighbors); // average velocity
        alignment = alignment.subtract(currentBoid.getVelocity()).scale(Constants.ALIGNMENTFACTOR);
    }

    return alignment;
}

    public BoidsPanel() {
        boids = new ArrayList<>();
        for (int i = 0; i < Constants.NUMBEROFBOIDS; i++) {
            boids.add(new Boid(Math.random()*Constants.WIDTH, Math.random()*Constants.HEIGHT,
                    Math.random()*2-1, Math.random()*2-1));
        }

        Timer timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();

        boidsAddTimer = new Timer(500, e -> {
            boids.add(new Boid(Math.random()*Constants.WIDTH, Math.random()*Constants.HEIGHT,
                Math.random()*2-1, Math.random()*2-1));
        });
        boidsAddTimer.start();
    }

    private void update() {
        for (Boid b : boids) {
            Vector2D jitter = new Vector2D(Math.random()-0.5, Math.random()-0.5).scale(0.1);
            b.setVelocity(
                    b.getVelocity()
                            .add(cohesion(b))
                            .add(separation(b))
                            .add(alignment(b))
                            .add(jitter)
            );
            b.update();
        }

        if (boids.size() >= Constants.MAXBOIDS) {
            boidsAddTimer.stop();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        for (Boid b : boids) b.draw(g2d);
    }
}