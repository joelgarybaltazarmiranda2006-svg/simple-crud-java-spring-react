@SpringBootTest
@TestPropertySource(properties = {
    "spring.sql.init.mode=never",
    "spring.jpa.hibernate.ddl-auto=none"
})
class ApplicationTests {
    @Test
    void contextLoads() {
    }
}