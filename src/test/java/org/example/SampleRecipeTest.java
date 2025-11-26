package org.example;

import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.java.JavaParser;
import org.openrewrite.test.RewriteTest;
import org.junit.jupiter.api.Test;

import static org.openrewrite.java.Assertions.java;

class SampleRecipeTest implements RewriteTest {
    @Test
    void test() {
        rewriteRun(
            spec -> spec
                .recipe(new SampleRecipe())
                .parser(JavaParser.fromJavaVersion().classpath("httpclient")),
            //language=java
            java(
                """
                  package org.example;

                  import org.apache.http.client.methods.HttpRequestBase;

                  public class A {
                    private final HttpRequestBase requestOld;

                    public void doSomething() {
                      String something = requestOld.getMethod();
                    }
                  }
                  """,
                """
                  package org.example;

                  import org.apache.hc.client5.http.classic.methods.HttpUriRequestBase;

                  public class A {
                    private final HttpUriRequestBase requestNew;

                    public void doSomething() {
                        String something = requestNew.getMethod();
                    }
                  }
                  """
            )
        );
    }
}
