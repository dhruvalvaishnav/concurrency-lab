```java
public final class ImmutableClassDesign {

    private final int id;
    private final String name;
    private final List<String> tags;

    public ImmutableClassDesign(int id, String name, List<String> tags) {
        this.id = id;
        this.name = name;
        this.tags = tags == null ? Collections.emptyList() : List.copyOf(tags);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public ImmutableClassDesign withId(int newId) {
        return new ImmutableClassDesign(newId, this.name, this.tags);
    }

    public ImmutableClassDesign withName(String newName) {
        return new ImmutableClassDesign(this.id, newName, this.tags);
    }

    public ImmutableClassDesign withTags(List<String> newTags) {
        return new ImmutableClassDesign(this.id, this.name, newTags);
    }
}
```