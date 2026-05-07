1️⃣ assertEquals
assertEquals(10, calculator.add(5, 5));
2️⃣ assertNotEquals
assertNotEquals(10, calculator.add(4, 5));
3️⃣ assertTrue

assertTrue(book.isBorrowed());
📌 example:
“After borrowing, book should be borrowed”
4️⃣ assertFalse

assertFalse(order.isPlaced());

📌 example:
“New order should not be placed initially”
5️⃣ assertNull


assertNull(library.findBook("XYZ"));

📌 example:
“Book not found case”

🧪 6️⃣ assertNotNull
assertNotNull(library.findBook("Java"));
🧪 7️⃣ assertThrows 


assertThrows(IllegalStateException.class,
() -> book.borrow());

📌 example:
“Borrow already borrowed book should throw exception”

🧪 8️⃣ assertAll (group test)
assertAll(
() -> assertEquals("Rahim", address.getName()),
() -> assertEquals("Sylhet", address.getDivision())
);

📌 example:
“Check multiple fields together”

🧪 9️⃣ @BeforeEach

👉 every test এর আগে run হয়

@BeforeEach
void setup() {
calculator = new Calculator();
}
🧪 🔟 @BeforeAll

👉 সব test এর আগে 1 বার run

@BeforeAll
static void init() {
System.out.println("Start test");
}
🧪 1️⃣1️⃣ @AfterEach

👉 প্রতিটি test এর পরে

🧪 1️⃣2️⃣ @AfterAll

👉 সব test শেষ হলে

🧪 1️⃣3️⃣ @DisplayName
@DisplayName("Test addition functionality")

👉 test name সুন্দর করে দেখায়

🧪 1️⃣4️⃣ @Test

👉 normal test method

@Test
void testAdd() {
assertEquals(5, 2+3);
}
🧪 1️⃣5️⃣ @RepeatedTest

👉 same test multiple times

@RepeatedTest(5)
void testMultiply() {
assertEquals(0, 0*5);
}
🧪 1️⃣6️⃣ @ParameterizedTest (🔥 very important)

👉 multiple input test একসাথে

@ParameterizedTest
@ValueSource(strings = {"madam", "racecar"})
void testPalindrome(String word) {
assertTrue(isPalindrome(word));
}
🧪 1️⃣7️⃣ @CsvSource (advanced parameter)
@ParameterizedTest
@CsvSource({
"madam, true",
"hello, false"
})
void test(String word, boolean expected) {
assertEquals(expected, isPalindrome(word));
}

1️⃣ assertArrayEquals (Array test)

👉 array একই কিনা check করে

int[] expected = {1, 2, 3};
int[] actual = {1, 2, 3};

assertArrayEquals(expected, actual);

📌 question:
“Test array output”

🧪 2️⃣ assertIterableEquals (List/Set)

👉 List বা Collection compare

List<Integer> expected = List.of(1,2,3);
List<Integer> actual = List.of(1,2,3);

assertIterableEquals(expected, actual);
🧪 3️⃣ fail()

👉 intentionally test fail করানো

fail("This test is not implemented yet");

📌 exam trick: incomplete test mark করতে

🧪 4️⃣ timeout test (🔥 important)

👉 method বেশি time নিলে fail

assertTimeout(Duration.ofSeconds(1), () -> {
Thread.sleep(500);
});

📌 question:
“Test performance / delay handling”

 5️⃣ assertDoesNotThrow

 exception না আসে কিনা

assertDoesNotThrow(() -> calculator.add(2, 3));

6️⃣ nested test (structure based)
@Nested
class OrderTest {
@Test
void testPlaceOrder() {}
}

grouping test cases

 7️⃣ Mockito (🔥 most important with service)

 mock object create করে test করা

@Mock
UserRepository repo;
common Mockito tools:
✔ when().thenReturn()
when(repo.findById(1)).thenReturn(user);

 fake data দিচ্ছে

✔ verify()
verify(repo).findById(1);

 method call হয়েছে কিনা check

✔ @InjectMocks

 service এ mock inject করে

@InjectMocks
UserService service;

 8️⃣ @Disabled

 test skip করতে

@Disabled
@Test
void testOldFeature() {}


9️⃣ Test Order (sequence control)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Order(1)


# selenium_junit

    <dependencies>

        <!-- JUnit 5 -->
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>${junit.version}</version>
            <scope>test</scope>
        </dependency>

        <!-- Mockito Core -->
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-core</artifactId>
            <version>${mockito.version}</version>
            <scope>test</scope>
        </dependency>

        <!-- Mockito + JUnit 5 -->
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-junit-jupiter</artifactId>
            <version>${mockito.version}</version>
            <scope>test</scope>
        </dependency>

    </dependencies>



