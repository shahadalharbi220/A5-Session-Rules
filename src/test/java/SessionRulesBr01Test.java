
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
public class SessionRulesBr01Test {
   @Test
   void sessionInsideExistingSession_isRejected() {
       SessionRules rules = new SessionRules();
       LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
       LocalDateTime end = start.plusHours(1);
       List<SessionRules.Slot> confirmed = Arrays.asList(new SessionRules.Slot(start, end));
       RuleViolationException error = assertThrows(RuleViolationException.class,
               () -> rules.checkNoOverlap(confirmed,
                       start.plusMinutes(10), end.minusMinutes(10)));
       assertEquals("SESSION_CONFLICT", error.getCode());
   }
   @Test
   void sessionEndingExactlyAtExistingStart_isAccepted() {
       SessionRules rules = new SessionRules();
       LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
       LocalDateTime end = start.plusHours(1);
       List<SessionRules.Slot> confirmed = Arrays.asList(new SessionRules.Slot(start, end));
       assertDoesNotThrow(() -> rules.checkNoOverlap(confirmed,
               start.minusMinutes(30), start));
   }
   @Test
   void sessionStartingExactlyAtExistingEnd_isAccepted() {
       SessionRules rules = new SessionRules();
       LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
       LocalDateTime end = start.plusHours(1);
       List<SessionRules.Slot> confirmed = Arrays.asList(new SessionRules.Slot(start, end));
       assertDoesNotThrow(() -> rules.checkNoOverlap(confirmed,
               end, end.plusMinutes(30)));
   }
   @Test
   void endBeforeStart_throwsIllegalArgument() {
       SessionRules rules = new SessionRules();
       LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
       LocalDateTime end = start.plusHours(1);
       List<SessionRules.Slot> confirmed = Arrays.asList(new SessionRules.Slot(start, end));
       assertThrows(IllegalArgumentException.class,
               () -> rules.checkNoOverlap(confirmed,
                       end.plusMinutes(30), end));
   }
}