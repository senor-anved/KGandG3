package vsu.cs;

import org.junit.jupiter.api.Test;
import static junit.framework.Assert.*;

import math.matrix.Matrix4f;
import math.point.Point3f;

import vsu.cs.transformations.*;


public class AffineBuilderTestFloat {
    private static final double EPSILON = 1E-6F;

    @Test
    void testScaleX() {
        Point3f point = new Point3f(2, 3, 4);
        Transformation transformation = new AffineBuilder().scaleX(5).build();
        Point3f result = transformation.apply(point);
        assertEquals(10, result.getX(), EPSILON);
        assertEquals(3, result.getY(), EPSILON);
        assertEquals(4, result.getZ(), EPSILON);
    }

    @Test
    void testScaleY() {
        Point3f point = new Point3f(2, 3, 4);
        Transformation transformation = new AffineBuilder().scaleY(5).build();
        Point3f result = transformation.apply(point);
        assertEquals(2, result.getX(), EPSILON);
        assertEquals(15, result.getY(), EPSILON);
        assertEquals(4, result.getZ(), EPSILON);
    }

    @Test
    void testScaleZ() {
        Point3f point = new Point3f(2, 3, 4);
        Transformation transformation = new AffineBuilder().scaleZ(5).build();
        Point3f result = transformation.apply(point);
        assertEquals(2, result.getX(), EPSILON);
        assertEquals(3, result.getY(), EPSILON);
        assertEquals(20, result.getZ(), EPSILON);
    }

    @Test
    void testScaleUniform() {
        Point3f point = new Point3f(1, 2, 3);
        Transformation transformation = new AffineBuilder().scaleUniform(5).build();
        Point3f result = transformation.apply(point);
        assertEquals(5, result.getX(), EPSILON);
        assertEquals(10, result.getY(), EPSILON);
        assertEquals(15,  result.getZ(), EPSILON);
    }

    @Test
    void testScaleZero() {
        Point3f point = new Point3f(1, 1, 1);
        Transformation transformation = new AffineBuilder().scale(0, 0, 0).build();
        Point3f result = transformation.apply(point);
        assertEquals(0, result.getX(), EPSILON);
        assertEquals(0, result.getY(), EPSILON);
        assertEquals(0, result.getZ(), EPSILON);
    }

    @Test
    void testRotateOnX() {
        Point3f point = new Point3f(0, 1, 0);
        Transformation transformation = new AffineBuilder().rotateX((float) (Math.PI/2)).build();
        Point3f result = transformation.apply(point);
        assertEquals(0, result.getX(), EPSILON);
        assertEquals(0, result.getY(), EPSILON);
        assertEquals(-1, result.getZ(), EPSILON);
    }

    @Test
    void testRotateOnXQuat() {
        Point3f point = new Point3f(0, 1, 0);
        Transformation transformation = new AffineBuilder().rotateXQuat((float) (Math.PI / 2)).build();
        Point3f result = transformation.apply(point);
        assertEquals(0, result.getX(), EPSILON);
        assertEquals(0, result.getY(), EPSILON);
        assertEquals(-1, result.getZ(), EPSILON);
    }

    @Test
    void testRotateOnY() {
        Point3f point = new Point3f(0, 0, 1);
        Transformation transformation = new AffineBuilder().rotateY((float) (Math.PI/2)).build();
        Point3f result = transformation.apply(point);
        assertEquals(1, result.getX(), EPSILON);
        assertEquals(0, result.getY(), EPSILON);
        assertEquals(0, result.getZ(), EPSILON);
    }

    @Test
    void testRotateOnYQuat() {
        Point3f point = new Point3f(0, 0, 1);
        Transformation transformation = new AffineBuilder().rotateYQuat((float) (Math.PI/2)).build();
        Point3f result = transformation.apply(point);
        assertEquals(1, result.getX(), EPSILON);
        assertEquals(0, result.getY(), EPSILON);
        assertEquals(0, result.getZ(), EPSILON);
    }

    @Test
    void testRotateOnZ() {
        Point3f point = new Point3f(1, 0, 0);
        Transformation transformation = new AffineBuilder().rotateZ((float) (Math.PI/2)).build();
        Point3f result = transformation.apply(point);
        assertEquals(0, result.getX(), EPSILON);
        assertEquals(-1, result.getY(), EPSILON);
        assertEquals(0, result.getZ(), EPSILON);
    }

    @Test
    void testRotateOnZQuat() {
        Point3f point = new Point3f(1, 0, 0);
        Transformation transformation = new AffineBuilder().rotateZQuat((float) (Math.PI/2)).build();
        Point3f result = transformation.apply(point);
        assertEquals(0, result.getX(), EPSILON);
        assertEquals(-1, result.getY(), EPSILON);
        assertEquals(0, result.getZ(), EPSILON);
    }

    @Test
    void testVerySmallAngles() {
        Point3f point = new Point3f(1, 0, 0);
        Transformation transformation = new AffineBuilder().rotateX(0.001F).rotateY(0.001F).rotate(Axis.Z, 0.001F).build();
        Point3f result = transformation.apply(point);

        assertTrue(Math.abs(result.getX() - 1) < 0.01);
        assertTrue(Math.abs(result.getY()) < 0.01);
        assertTrue(Math.abs(result.getZ()) < 0.01);
    }

    @Test
    void testLargeAngles() {
        Point3f point = new Point3f(1, 0, 0);
        Transformation transformation = new AffineBuilder().rotateX((float) (Math.PI*3)).rotateY((float) (Math.PI * 2)).build();
        Point3f result = transformation.apply(point);

        assertFalse(Double.isNaN(result.getX()));
        assertFalse(Double.isNaN(result.getY()));
        assertFalse(Double.isNaN(result.getZ()));
    }

    @Test
    void testScaleThenTranslate() {
        Point3f point = new Point3f(1, 1, 1);
        Transformation transformation = new AffineBuilder().scale(2, 2, 2).translate(10, 10, 10).build();
        Point3f result = transformation.apply(point);

        assertEquals(12, result.getX(), EPSILON);
        assertEquals(12, result.getY(), EPSILON);
        assertEquals(12, result.getZ(), EPSILON);
    }

    @Test
    void testTranslateThenScale() {
        Point3f point = new Point3f(1, 1, 1);
        Transformation transformation = new AffineBuilder().translate(10, 10, 10).scale(2, 2, 2).build();
        Point3f result = transformation.apply(point);

        assertEquals(22, result.getX(), EPSILON);
        assertEquals(22, result.getY(), EPSILON);
        assertEquals(22, result.getZ(), EPSILON);
    }

    @Test
    void testComplexTransformation() {
        Point3f point = new Point3f(1, 2, 3);

        Transformation transformation = new AffineBuilder()
                .translate(5, 10, 15)
                .rotateX((float) (Math.PI / 4))
                .rotateY((float) (Math.PI / 3))
                .scale(2, 0.5F, 3)
                .translate(-1, -2, -3)
                .build();

        Point3f result = transformation.apply(point);

        assertFalse(Double.isNaN(result.getX()));
        assertFalse(Double.isNaN(result.getY()));
        assertFalse(Double.isNaN(result.getZ()));
    }

    @Test
    void testMultipleScaleOperations() {
        Point3f point = new Point3f(2, 3, 4);

        Transformation transformation = new AffineBuilder()
                .scaleX(2)
                .scaleY(3)
                .scaleZ(4)
                .scaleUniform(0.5F)
                .build();
        Point3f result = transformation.apply(point);

        assertEquals(2, result.getX(), EPSILON);  // 2 * 2 * 0.5 = 2
        assertEquals(4.5, result.getY(), EPSILON); // 3 * 3 * 0.5 = 4.5
        assertEquals(8, result.getZ(), EPSILON);   // 4 * 4 * 0.5 = 8
    }

    @Test
    void testMatrixQuaternionEquivalence() {
        Point3f point = new Point3f(2, 3, 4);

        Transformation transformation = new AffineBuilder()
                .rotateX((float) Math.PI / 3)
                .rotateY((float) Math.PI / 4)
                .rotateZ((float) Math.PI / 6)
                .build();

        Point3f matrixResult = transformation.apply(point);

        Transformation transformation1 = new AffineBuilder()
                .rotateXQuat((float) (Math.PI / 3))
                .rotateYQuat((float) (Math.PI / 4))
                .rotateZQuat((float) (Math.PI / 6))
                .build();

        Point3f quatResult = transformation1.apply(point);

        assertEquals(matrixResult.getX(), quatResult.getX(), EPSILON);
        assertEquals(matrixResult.getY(), quatResult.getY(), EPSILON);
        assertEquals(matrixResult.getZ(), quatResult.getZ(), EPSILON);
    }

    @Test
    void testIdentity() {
        Point3f point = new Point3f(1, 2, 3);
        Point3f result = new AffineBuilder().build().apply(point);

        assertEquals(1, result.getX(), EPSILON);
        assertEquals(2, result.getY(), EPSILON);
        assertEquals(3, result.getZ(), EPSILON);
    }

    @Test
    void testConsistency() {
        CompositeTransformation composite = new CompositeTransformation();
        composite.add(new TranslationTransformation(10, 0, 0));
        composite.add(new ScaleTransformation(2, 2, 2));

        Point3f point = new Point3f(1, 1, 1);

        Point3f viaApply = composite.apply(point);
        Point3f viaMatrix = new Point3f();
        composite.getMatrix().transform(point, viaMatrix);

        assertEquals(viaApply.getX(), viaMatrix.getX(), EPSILON);
        assertEquals(viaApply.getY(), viaMatrix.getY(), EPSILON);
        assertEquals(viaApply.getZ(), viaMatrix.getZ(), EPSILON);
    }

    @Test
    void testEmptyComposite() {
        CompositeTransformation composite = new CompositeTransformation();
        Point3f point = new Point3f(1, 2, 3);
        Point3f result = composite.apply(point);

        assertEquals(1, result.getX(), EPSILON);
        assertEquals(2, result.getY(), EPSILON);
        assertEquals(3, result.getZ(), EPSILON);
    }

    @Test
    public void testSaveRestoreBasic() {
        AffineBuilder builder = new AffineBuilder();

        builder.translateX(10).translateY(20).scaleX(2).scaleY(3);
        Matrix4f originalMatrix = builder.build().getMatrix();

        SaveTransformation savedState = builder.saveState();

        assertMatrixEquals(originalMatrix, savedState.getMatrix());

        builder.rotateY(45).translate(Axis.X, -5);

        builder.restoreState(savedState);
        Matrix4f restoredMatrix = builder.build().getMatrix();

        assertMatrixEquals(originalMatrix, restoredMatrix);
    }

    private void assertMatrixEquals(Matrix4f a, Matrix4f b) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                assertEquals(a.getElement(i, j), b.getElement(i, j), EPSILON);
            }
        }
    }

    @Test
    public void testOperationsAfterRestore() {
        AffineBuilder builder = new AffineBuilder();

        builder.translateX(10).translateY(20);
        SaveTransformation saved = builder.saveState();

        builder.restoreState(saved);
        builder.scaleX(2).scaleY(2);
        Matrix4f scaledAfterRestore = builder.build().getMatrix();

        AffineBuilder reference = new AffineBuilder();
        reference.translateX(10).translateY(20).scaleX(2).scaleY(2);
        Matrix4f referenceMatrix = reference.build().getMatrix();

        assertMatrixEquals(referenceMatrix, scaledAfterRestore);
    }

    @Test
    public void testMultipleSaveRestoreCycles() {
        AffineBuilder builder = new AffineBuilder();

        builder.translateX(10);
        SaveTransformation state1 = builder.saveState();

        builder.scaleX(2);
        SaveTransformation state2 = builder.saveState();

        builder.restoreState(state1);
        assertMatrixEquals(state1.getMatrix(), builder.build().getMatrix());

        builder.rotateY(30);

        builder.restoreState(state2);
        assertMatrixEquals(state2.getMatrix(), builder.build().getMatrix());

        assertMatrixEquals(state1.getMatrix(), state1.getMatrix());
    }

}
