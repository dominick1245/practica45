# UTEQ Informa — Android + Supabase

Aplicación Android nativa (Kotlin) que muestra información institucional de la
Universidad Técnica Estatal de Quevedo, consultando Supabase con el SDK de Kotlin:

- **Noticias UTEQ**: últimas 10 noticias (tabla `noticias`).
- **Resúmenes semanales**: últimos 10 videos de YouTube (tabla `videos_youtube`).
- **Revista Mensual UTEQ**: últimas 10 ediciones (tabla `revistas`).

Usa `ListView` con adaptadores personalizados, Glide para las imágenes e
Intents para abrir los enlaces en el navegador o en YouTube.

## Configuración

1. Crear las tablas y datos ejecutando `supabase_todo.sql` en el SQL Editor de Supabase.
2. Crear el archivo `local.properties` en la raíz (no se sube al repositorio):

   ```properties
   sdk.dir=C\:\\Users\\<usuario>\\AppData\\Local\\Android\\Sdk
   SUPABASE_URL=https\://<proyecto>.supabase.co
   SUPABASE_KEY=<clave publishable / anon>
   ```

3. Abrir en Android Studio y ejecutar.
<img width="552" height="116" alt="image" src="https://github.com/user-attachments/assets/dd92714e-727c-4b41-b063-cc4bc722ec4a" />
