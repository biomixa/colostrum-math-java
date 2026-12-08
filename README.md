# colostrum-math (Java)

Tiny, dependency-free Java helpers for powder-supplement label math: servings per jar, days per jar,
IgG per serving from an IgG percentage, cost per serving and cost per gram of IgG, plus a check that
the label's numbers add up.

```xml
<dependency>
  <groupId>io.github.biomixa</groupId>
  <artifactId>colostrum-math</artifactId>
  <version>1.0.0</version>
</dependency>
```

```java
import io.github.biomixa.colostrum.ColostrumMath;

int days = ColostrumMath.daysPerJar(120, 2, 1);               // 60
double igg = ColostrumMath.igGPerServingMg(2, 30);            // 600.0 mg
double perServing = ColostrumMath.costPerServing(79.99, 120, 2); // ~1.33
boolean ok = ColostrumMath.labelAddsUp(120, 2, 60, 5);        // true
```

Java 8+. MIT license. Maintained by BIOMIXA, Irvine, California - background on serving sizes:
[how much colostrum per day](https://biomixa.com/blogs/news/how-much-colostrum-per-day).
A JavaScript version lives in [biomixa/colostrum-math-js](https://github.com/biomixa/colostrum-math-js).

Not medical advice. These statements have not been evaluated by the Food and Drug Administration.
