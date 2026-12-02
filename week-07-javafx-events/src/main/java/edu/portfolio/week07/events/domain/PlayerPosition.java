package edu.portfolio.week07.events.domain;

/** Immutable 2D position constrained to the playable rectangle. */
public record PlayerPosition(double x, double y) {
    public PlayerPosition {
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
            throw new IllegalArgumentException("Coordinates must be finite");
        }
    }

    public PlayerPosition move(Direction direction, double step, double minX, double minY,
                               double maxX, double maxY) {
        if (direction == null) throw new IllegalArgumentException("direction is required");
        if (!Double.isFinite(step) || step < 0 || minX > maxX || minY > maxY) {
            throw new IllegalArgumentException("Invalid step or bounds");
        }
        double nextX = x + direction.dx() * step;
        double nextY = y + direction.dy() * step;
        return new PlayerPosition(Math.max(minX, Math.min(nextX, maxX)), Math.max(minY, Math.min(nextY, maxY)));
    }

    public enum Direction {
        UP(0, -1), DOWN(0, 1), LEFT(-1, 0), RIGHT(1, 0);
        private final int dx;
        private final int dy;
        Direction(int dx, int dy) { this.dx = dx; this.dy = dy; }
        public int dx() { return dx; }
        public int dy() { return dy; }
    }
}
