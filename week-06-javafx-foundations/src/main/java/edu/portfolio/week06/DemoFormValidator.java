package edu.portfolio.week06;

/** Small deterministic form rule; this is not authentication or credential verification. */
public final class DemoFormValidator {
    public enum Result { COMPLETE, MISSING_NAME, MISSING_NOTE }

    public Result validate(String name, String note) {
        if (name == null || name.isBlank()) return Result.MISSING_NAME;
        if (note == null || note.isBlank()) return Result.MISSING_NOTE;
        return Result.COMPLETE;
    }
}
