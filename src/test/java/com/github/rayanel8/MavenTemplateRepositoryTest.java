package com.github.rayanel8;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.github.rayanel8.MavenTemplateRepository;

/**
 * Unit-level testing for {@link MavenTemplateRepository} object.
 */
public class MavenTemplateRepositoryTest {

    @Test
    public void shouldCreateJavaRepositoryTemplateMain() {
        MavenTemplateRepository main = new MavenTemplateRepository();
        Assertions.assertNotNull(main);
    }

}
