import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.Test;

// BR-02 Tutor verified - owner: Hadeel Alrashidi
class SessionRulesBr02Test {

    @Test
    void unverifiedSubject_isRejected() {
        SessionRules rules = new SessionRules();
        Set<String> verified = new HashSet<>(Arrays.asList("Math"));

        RuleViolationException error = assertThrows(RuleViolationException.class,
                () -> rules.checkTutorVerified(verified, "Physics"));

        assertEquals("TUTOR_NOT_VERIFIED", error.getCode());
    }

    @Test
    void verifiedSubject_isAccepted() {
        SessionRules rules = new SessionRules();
        Set<String> verified = new HashSet<>(Arrays.asList("Math"));

        assertDoesNotThrow(() -> rules.checkTutorVerified(verified, "Math"));
    }

    @Test
    void subjectMatch_ignoresCase() {
        SessionRules rules = new SessionRules();
        Set<String> verified = new HashSet<>(Arrays.asList("Math"));

        assertDoesNotThrow(() -> rules.checkTutorVerified(verified, "mATH"));
    }

    @Test
    void emptySubject_throwsIllegalArgument() {
        SessionRules rules = new SessionRules();
        Set<String> verified = new HashSet<>(Arrays.asList("Math"));

        assertThrows(IllegalArgumentException.class,
                () -> rules.checkTutorVerified(verified, ""));
    }

    @Test
    void partOfSubjectName_isRejected() {
        SessionRules rules = new SessionRules();
        Set<String> verified = new HashSet<>(Arrays.asList("Math"));

        RuleViolationException error = assertThrows(RuleViolationException.class,
                () -> rules.checkTutorVerified(verified, "Mat"));

        assertEquals("TUTOR_NOT_VERIFIED", error.getCode());
    }

    @Test
    void tutorWithNoVerifiedSubjects_isRejected() {
        SessionRules rules = new SessionRules();
        Set<String> verified = new HashSet<>();

        RuleViolationException error = assertThrows(RuleViolationException.class,
                () -> rules.checkTutorVerified(verified, "Math"));

        assertEquals("TUTOR_NOT_VERIFIED", error.getCode());
    }
}
