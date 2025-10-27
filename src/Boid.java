import java.awt.*;

public class Boid {
    public Vector2D position;
    public Vector2D velocity;

    public Boid(double x, double y, double vx, double vy) {
        this.position = new Vector2D(x, y);
        this.velocity = new Vector2D(vx, vy);
    }

    public Vector2D getPosition() {
        return this.position;
    }

    public Vector2D getVelocity() {
        return this.velocity;
    }

    public void setVelocity(Vector2D newVelocity) {
        this.velocity = newVelocity;
    }

    private double getRotationAngle() {
        return Math.atan2(velocity.y, velocity.x);
    }

    public void update() {
        position = position.add(this.velocity);
        if (velocity.magnitude() > Constants.MAXSPEED) {
            velocity = velocity.normalize().scale(Constants.MAXSPEED);
        } else if (velocity.magnitude() < Constants.MINSPEED) {
            velocity = velocity.normalize().scale(Constants.MINSPEED);
        }
        position.x = ((position.x % Constants.WIDTH) + Constants.WIDTH) % Constants.WIDTH;
        position.y = ((position.y % Constants.HEIGHT) + Constants.HEIGHT) % Constants.HEIGHT;
    }

    public void draw(Graphics2D g) {
        double angle = getRotationAngle();

        int[] baseX = {10, -5, -5};
        int[] baseY = {0, -5, 5};

        int[] x = new int[3];
        int[] y = new int[3];

        for (int i = 0; i < 3; i++) {
            double xr = baseX[i] * Math.cos(angle) - baseY[i] * Math.sin(angle);
            double yr = baseX[i] * Math.sin(angle) + baseY[i] * Math.cos(angle);

            x[i] = (int) (position.x + xr);
            y[i] = (int) (position.y + yr);
        }

        g.drawPolygon(x, y, 3);
        g.fillPolygon(x, y, 3);
    }
}
