package ps.disergent.client;

public class Renderable extends Cacheable {

    public int modelHeight = 1000;
    public Vertex vertices[];

    
    public void render(int x, int y, int orientation, int l, int i1, int j1, int k1, int l1, int height, int id) {
        Model body = getRotatedModel();
        if (body == null) return;

        modelHeight = body.modelHeight;

        if (this instanceof Player) {
            Player p = (Player) this;

            // draw highlighted parts in flat color (RuneLite-style)
            int save = Texture.overrideColor;
            try {
                for (int s = 0; s < p.highlightModels.length; s++) {
                    if (!p.highlightEnabled[s]) continue;
                    Model part = p.highlightModels[s];
                    if (part == null) continue;

                    Texture.overrideColor = p.highlightColors[s]; // activates flat in Model.java
                    part.render(x, y, orientation, l, i1, j1, k1, l1, height, id);
                }
            } finally {
                Texture.overrideColor = save;
            }
        }

        // normal full player render
        body.render(x, y, orientation, l, i1, j1, k1, l1, height, id);
    }

    Model getRotatedModel() { return null; }
}
