package zona_fit;


import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBImage;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public class Main {

    private long window;
    private int fondoTexture;
    private float rotationY = 0f;

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {

        init();

        loop();

        glfwDestroyWindow(window);
        glfwTerminate();
    }

    private void init() {

        if (!glfwInit()) {
            throw new IllegalStateException("GLFW no pudo inicializarse");
        }

        long monitor = glfwGetPrimaryMonitor();

        window = glfwCreateWindow(
                1280,
                720,
                "Maneki Neko 3D",
                0,
                0
        );


        // VERIFICA SI LA VENTANA EXISTE
        if (window == 0) {
            throw new RuntimeException("No se pudo crear la ventana");
        }

        // HACE EL CONTEXTO ACTUAL
        glfwMakeContextCurrent(window);

        // IMPORTANTE
        glfwShowWindow(window);

        // CREA CAPACIDADES OPENGL
        GL.createCapabilities();

        glEnable(GL_DEPTH_TEST);

        glClearColor(0.1f, 0.1f, 0.1f, 1f);

        glMatrixMode(GL_PROJECTION);
        glLoadIdentity();

        float aspect = 800f / 600f;

        glFrustum(-aspect, aspect, -1, 1, 1, 100);

        glMatrixMode(GL_MODELVIEW);
        glEnable(GL_TEXTURE_2D);
        fondoTexture = loadTexture("src/main/resources/fondo.png");
    }
    //Se limpia la pantlla,despues se dibuja el fondo con textura y se
    //dibuja el gato
    private void loop() {

        while (!glfwWindowShouldClose(window)) {

            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

            // Reinicia transformaciones


            drawBackground();
            glDisable(GL_TEXTURE_2D);
            glLoadIdentity();

            // Aleja la cámara
            glTranslatef(0f, -0.4f, -8f);

            glRotatef(rotationY, 0f, 1f, 0f);
            // LEFT
            if (glfwGetKey(window, GLFW_KEY_LEFT) == GLFW_PRESS) {
                rotationY -= 1.5f;
            }

            // RIGHT
            if (glfwGetKey(window, GLFW_KEY_RIGHT) == GLFW_PRESS) {
                rotationY += 1.5f;
            }

            // Dibuja el gato
            drawCat();

            glfwSwapBuffers(window);
            glfwPollEvents();
            glEnable(GL_TEXTURE_2D);

            if (glfwGetKey(window, GLFW_KEY_ESCAPE) == GLFW_PRESS) {
                glfwSetWindowShouldClose(window, true);
            }
        }
    }
    //Metodo para dibujar el gato dandole formas a las esferas con el metodo
     //drawShpere
    private void drawCat() {

        // CUERPO
        glPushMatrix();
        glTranslatef(0f, -1.0f, 0f);
        glScalef(1.9f, 1.8f, 1.7f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 40, 40);
        glPopMatrix();

        // PANZA / BASE SENTADA
        glPushMatrix();
        glTranslatef(0f, -2.0f, 0.25f);
        glScalef(1.6f, 0.8f, 1.3f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 35, 35);
        glPopMatrix();

        // CABEZA
        glPushMatrix();
        glTranslatef(0f, 1.6f, 0f);
        glScalef(1.7f, 1.5f, 1.5f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 40, 40);
        glPopMatrix();

        // OREJA IZQUIERDA
        glPushMatrix();
        glTranslatef(-0.82f, 2.95f, 0f);
        glRotatef(-18f, 0f, 0f, 1f);
        glScalef(0.35f, 0.7f, 0.25f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

        // OREJA DERECHA
        glPushMatrix();
        glTranslatef(0.82f, 2.95f, 0f);
        glRotatef(18f, 0f, 0f, 1f);
        glScalef(0.35f, 0.7f, 0.25f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

        // INTERIOR OREJA IZQUIERDA
        glPushMatrix();
        glTranslatef(-0.82f, 2.98f, 0.08f);
        glRotatef(-18f, 0f, 0f, 1f);
        glScalef(0.18f, 0.4f, 0.08f);
        glColor3f(1f, 0.05f, 0.05f);
        drawSphere(1f, 20, 20);
        glPopMatrix();

        // INTERIOR OREJA DERECHA
        glPushMatrix();
        glTranslatef(0.82f, 2.98f, 0.08f);
        glRotatef(18f, 0f, 0f, 1f);
        glScalef(0.18f, 0.4f, 0.08f);
        glColor3f(1f, 0.05f, 0.05f);
        drawSphere(1f, 20, 20);
        glPopMatrix();

        // BIGOTES IZQUIERDOS
        glColor3f(1f, 0.4f, 0.6f);
        for(int i = 0; i < 3; i++) {
            glBegin(GL_LINES);
            // Punto cerca del hocico
            glVertex3f(
                    -0.45f,
                    1.45f - i * 0.18f,
                    1.52f
            );
            // Punto mucho más afuera
            glVertex3f(
                    -1.25f,
                    1.28f - i * 0.12f,
                    1.7f
            );
            glEnd();
        }

        // BIGOTES DERECHOS
        for(int i = 0; i < 3; i++) {
            glBegin(GL_LINES);
            glVertex3f(
                    0.45f,
                    1.45f - i * 0.18f,
                    1.52f
            );
            glVertex3f(
                    1.25f,
                    1.28f - i * 0.12f,
                    1.7f
            );
            glEnd();
        }

        // MEJILLA IZQUIERDA
        glPushMatrix();
        glTranslatef(-0.6f, 1.2f, 1.85f);
        glScalef(0.35f, 0.2f, 0.05f);
        glColor3f(1f, 0.75f, 0.85f);
        drawSphere(1f, 20, 20);
        glPopMatrix();

         // MEJILLA DERECHA
        glPushMatrix();
        glTranslatef(0.6f, 1.2f, 1.85f);
        glScalef(0.35f, 0.2f, 0.05f);
        glColor3f(1f, 0.75f, 0.85f);
        drawSphere(1f, 20, 20);
        glPopMatrix();

        // COLLAR ROJO
        glPushMatrix();
        glTranslatef(0f, 0.55f, 0f);
        glScalef(1.55f, 0.18f, 1.55f);
        glColor3f(1f, 0.1f, 0.1f);
        drawSphere(1f, 30, 30);

        glPopMatrix();

        // MEDALLA
        glPushMatrix();
        glTranslatef(0f, -0.05f, 1.45f);
        glScalef(1f, 1f, 0.2f);
        glColor3f(1f, 0.75f, 0.1f);
        drawSphere(0.32f, 25, 25);
        glPopMatrix();

        // PATA IZQUIERDA
        glPushMatrix();
        glTranslatef(-0.65f, -2.55f, 0.9f);
        glScalef(0.65f, 0.35f, 0.65f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

         // PATA DERECHA
        glPushMatrix();
        glTranslatef(0.65f, -2.55f, 0.9f);
        glScalef(0.65f, 0.35f, 0.65f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

        // BRAZO IZQUIERDO
        glPushMatrix();
        glTranslatef(-1.35f, -0.8f, 0.55f);
        glRotatef(-18f, 0f, 0f, 1f);
        glScalef(0.4f, 1.1f, 0.35f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

        // BRAZO DERECHO SALUDANDO / PATA
        glPushMatrix();

         // Hombro
        glTranslatef(1.15f, 0.55f, 1.0f);

        // Movimiento de saludo REAL
        float brazoAngulo =
                -85f + (float)Math.sin(glfwGetTime() * 4f) * 50f;//Funcion para que el angulo de la pata saludando cambie con el tiempo

        // Rotación hacia adelante/atrás
        glRotatef(brazoAngulo, 1f, 0f, 0f);

        // Brazo principal
        glPushMatrix();
        glTranslatef(0f, -0.7f, 0f);
        glScalef(0.38f, 1.1f, 0.38f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

         // MANITA
        glPushMatrix();

         // Ahora queda ARRIBA correctamente
        glTranslatef(0f, -1.45f, -0.12f);
        glScalef(0.6f, 0.45f, 0.4f);
        glColor3f(1f, 1f, 1f);
        drawSphere(1f, 25, 25);
        glPopMatrix();

        // DEDITOS ROSAS
        glColor3f(1f, 0.65f, 0.65f);

        // Izquierdo
        glPushMatrix();
        glTranslatef(-0.22f, -1.58f, -0.42f);
        glScalef(0.08f, 0.18f, 0.08f);
        drawSphere(1f, 12, 12);
        glPopMatrix();

         // Centro
        glPushMatrix();
        glTranslatef(0f, -1.65f, -0.45f);
        glScalef(0.08f, 0.18f, 0.08f);
        drawSphere(1f, 12, 12);
        glPopMatrix();

        // Derecho
        glPushMatrix();
        glTranslatef(0.22f, -1.58f, -0.42f);
        glScalef(0.08f, 0.18f, 0.08f);
        drawSphere(1f, 12, 12);
        glPopMatrix();
        glPopMatrix();

        // OJO IZQUIERDO
        glColor3f(0f, 0f, 0f);

        glBegin(GL_LINE_STRIP);//metodo para dibujar los ojos

        for (float t = 0f; t <= 3.14f; t += 0.1f) {

            glVertex3f(
                    -0.55f + 0.3f * (float)Math.cos(t),
                    1.95f + 0.18f * (float)Math.sin(t),
                    1.48f
            );
        }

        glEnd();

         // OJO DERECHO
        glColor3f(0f, 0f, 0f);

        glBegin(GL_LINE_STRIP);

        for (float t = 0f; t <= 3.14f; t += 0.1f) {

            glVertex3f(
                    0.55f + 0.3f * (float)Math.cos(t),
                    1.95f + 0.18f * (float)Math.sin(t),
                    1.48f
            );
        }

        glEnd();

        // NARIZ
        glPushMatrix();

        glTranslatef(0f, 1.55f, 1.5f);
        glColor3f(1f, 0.1f, 0.2f);
        drawSphere(0.1f, 15, 15);
        glPopMatrix();
    }
    //Metodo para dibujar esferas y dibujarlas en la pantalla
    private void drawSphere(float radius, int stacks, int slices) {

        for (int i = 0; i < stacks; i++) {

            float lat0 = (float) Math.PI * (-0.5f + (float) i / stacks);
            float z0 = (float) Math.sin(lat0);
            float zr0 = (float) Math.cos(lat0);

            float lat1 = (float) Math.PI * (-0.5f + (float) (i + 1) / stacks);
            float z1 = (float) Math.sin(lat1);
            float zr1 = (float) Math.cos(lat1);

            glBegin(GL_QUAD_STRIP);

            for (int j = 0; j <= slices; j++) {

                float lng = 2f * (float) Math.PI * (float) j / slices;

                float x = (float) Math.cos(lng);
                float y = (float) Math.sin(lng);

                glVertex3f(
                        radius * x * zr0,
                        radius * y * zr0,
                        radius * z0
                );

                glVertex3f(
                        radius * x * zr1,
                        radius * y * zr1,
                        radius * z1
                );
            }

            glEnd();
        }
    }
    //Metodo para cargar la textura del fondo
    private int loadTexture(String path) {

        IntBuffer width = BufferUtils.createIntBuffer(1);
        IntBuffer height = BufferUtils.createIntBuffer(1);
        IntBuffer channels = BufferUtils.createIntBuffer(1);

        STBImage.stbi_set_flip_vertically_on_load(true);

        ByteBuffer image = STBImage.stbi_load(path, width, height, channels, 4);

        if (image == null) {
            throw new RuntimeException("No se pudo cargar la textura: " + path);
        }

        int textureID = glGenTextures();

        glBindTexture(GL_TEXTURE_2D, textureID);

        glTexImage2D(
                GL_TEXTURE_2D,
                0,
                GL_RGBA,
                width.get(0),
                height.get(0),
                0,
                GL_RGBA,
                GL_UNSIGNED_BYTE,
                image
        );

        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);

        STBImage.stbi_image_free(image);

        return textureID;
    }

    private void drawBackground() {

        glDisable(GL_DEPTH_TEST);

        glMatrixMode(GL_MODELVIEW);
        glPushMatrix();

        glLoadIdentity();

        glTranslatef(0f, 0f, -9f);

        glBindTexture(GL_TEXTURE_2D, fondoTexture);
        glColor3f(1f, 1f, 1f);

        glBegin(GL_QUADS);

        glTexCoord2f(0f, 0f);
        glVertex3f(-16f, -10f, 0f);

        glTexCoord2f(1f, 0f);
        glVertex3f(16f, -10f, 0f);

        glTexCoord2f(1f, 1f);
        glVertex3f(16f, 10f, 0f);

        glTexCoord2f(0f, 1f);
        glVertex3f(-16f, 10f, 0f);

        glEnd();

        glPopMatrix();

        glEnable(GL_DEPTH_TEST);
    }



}