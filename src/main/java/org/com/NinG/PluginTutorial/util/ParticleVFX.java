    package org.com.NinG.PluginTutorial.util;

    import org.bukkit.Location;
    import org.bukkit.Particle;

    public class ParticleVFX {
        public void drawCircle(Location centro, double raio, int particulas) {

            for (int i = 0; i < particulas; i++) {
                double angulo = 2 * Math.PI * i / particulas;
                double x = centro.getX() + raio * Math.cos(angulo);
                double z = centro.getZ() + raio * Math.sin(angulo);

                centro.getWorld().spawnParticle(Particle.FLAME, x, centro.getY(), z, 1,0,0,0,0);
            }
        }

        public void drawCylinder(Location base, double raio, int particulas, double altura, double passoY) {
            for (double h = 0; h <= altura; h += passoY) {
                drawCircle(base.clone().add(0, h, 0), raio, particulas);
            }
        }
    }
