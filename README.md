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
<img width="385" height="442" alt="WhatsApp Image 2026-12-01 at 09 57 09" src="https://github.com/user-attachments/assets/e8044eb6-79b1-4165-b9e3-42e530896a1d" />
<img width="620" height="692" alt="WhatsApp Image 2026-12-01 at 09 56 53" src="https://github.com/user-attachments/assets/b45b23b3-6a26-4d8b-a045-3ea6dfb58f38" />


