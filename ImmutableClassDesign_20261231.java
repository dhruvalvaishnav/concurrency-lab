```java
public final class ImmutableClassDesign {

    private final String field1;
    private final int field2;
    private final List<String> field3;

    public ImmutableClassDesign(String field1, int field2, List<String> field3) {
        this.field1 = field1;
        this.field2 = field2;
        this.field3 = List.copyOf(field3);
    }

    public String getField1() {
        return field1;
    }

    public int getField2() {
        return field2;
    }

    public List<String> getField3() {
        return field3;
    }

    public ImmutableClassDesign withField1(String field1) {
        return new ImmutableClassDesign(field1, this.field2, this.field3);
    }

    public ImmutableClassDesign withField2(int field2) {
        return new ImmutableClassDesign(this.field1, field2, this.field3);
    }

    public ImmutableClassDesign withField3(List<String> field3) {
        return new ImmutableClassDesign(this.field1, this.field2, field3);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ImmutableClassDesign)) return false;
        ImmutableClassDesign that = (ImmutableClassDesign) o;
        return field2 == that.field2 &&
               Objects.equals(field1, that.field1) &&
               Objects.equals(field3, that.field3);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field1, field2, field3);
    }

    @Override