public class Entity {

    public String Tag;

    public void setTag(String tag) {
        Tag = tag;
    }

    public final boolean Destroyable;

    public boolean isDestroyable() {
        return Destroyable;
    }

    public Entity(String Tag,boolean Destroyable) {
        this.Tag = Tag;
        this.Destroyable = Destroyable;
    }

    @Override
    public String toString() {
        return Tag;
    }
}