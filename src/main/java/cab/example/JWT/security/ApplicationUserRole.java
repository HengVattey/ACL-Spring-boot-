package cab.example.JWT.security;

import com.google.common.collect.Sets;
import org.springframework.http.codec.ResourceHttpMessageWriter;

import java.util.Set;

import static cab.example.JWT.security.ApplicationUserPermission.*;

public enum ApplicationUserRole {
    STUDENT(Sets.newHashSet()),
    ADMIN(Sets.newHashSet(STUDENT_READ, STUDENT_WRITE, COURSE_READ, COURSE_WRITE)),
ADMINTRAINEE(Sets.newHashSet(STUDENT_READ, COURSE_READ));

    private static ApplicationUserPermission COURSE_RREAD;
    private final Set<ApplicationUserPermission> permissions;

    ApplicationUserRole(Set<ApplicationUserPermission> permissions) {
        this.permissions = permissions;
    }


}
