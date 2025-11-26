package org.example;

import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.JavaTemplate;
import org.openrewrite.java.MethodMatcher;
import org.openrewrite.java.TypeMatcher;
import org.openrewrite.java.tree.J;

public class SampleRecipe extends Recipe {
//    private final TypeMatcher typeMatcher = new TypeMatcher("org.apache.http.client.methods.HttpRequestBase");
//    private final MethodMatcher methodMatcher = new MethodMatcher("org.apache.http.client.methods.HttRequestBase getMethod()");

    @Override
    public String getDisplayName() {
        return "Sample recipe";
    }

    @Override
    public String getDescription() {
        return "Sample recipe.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new JavaIsoVisitor<>() {
            @Override
            public J.VariableDeclarations visitVariableDeclarations(J.VariableDeclarations multiVariable, ExecutionContext ctx) {
                J.VariableDeclarations vds = super.visitVariableDeclarations(multiVariable, ctx);
//                if (typeMatcher.matches(vds.getType())) {
//                    return JavaTemplate
//                        .builder("private final HttpUriRequestBase requestNew;")
//                        .imports("org.apache.hc.client5.http.classic.methods.HttpUriRequestBase")
//                        .build()
//                        .apply(getCursor(), vds.getCoordinates().replace());
//                }
                return vds;
            }

            @Override
            public J.MethodInvocation visitMethodInvocation(J.MethodInvocation method, ExecutionContext ctx) {
                J.MethodInvocation m = super.visitMethodInvocation(method, ctx);
//                if (methodMatcher.matches(m)) {
//                    return JavaTemplate
//                        .builder("requestNew.getMethod();")
//                        .build()
//                        .apply(getCursor(), m.getCoordinates().replace());
//                }
                return m;
            }
        };
    }
}
