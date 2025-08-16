package playground;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Prepare {

	public static void main(String[] args) {

		String s1 = """
				Java 17 to 21 secutirty changes
					 -> TLS 1.2 TO 1.3
					 -> SHA 256, SHA 224,SHA 
				""";

		String s2 = """
					 Entuity Class Comparable -> compareTo 
						Collections.sort(list);
					
					 Custom Orderinf Comparator, compare(E1, E2)
					   public class NameComparator implements Comparator<Employee> {
						    @Override
						    public int compare(Employee e1, Employee e2) {
						        return e1.name.compareTo(e2.name);
						    }
						}
						
						Collections.sort(list, new NameComparator());
						Collections.sort(list, Comparator.comparing(Employee::name).reversed())
				""";
		List
		.of(List.of(1, 2),
				List.of(3, 4))
		.stream()
		.flatMap(Collection::stream)
		.toList();

		List<String> input1 = new ArrayList<>(List.of("ARC", "BED", "ZADS"));
		input1.sort(Comparator.comparing(String::valueOf).reversed());
		System.out.println(input1);

		List<String> input2 = new ArrayList<>(List.of("ABC", "CBA", "ZADS"));
		System.out.println(input2.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));

		List<String> input3 = new ArrayList<>(List.of("ABC", "CBA", "ZADS"));
		Map<String, List<String>> output3 =  input3.stream().collect(Collectors.groupingBy((s) -> {
			char[] charArray = s.toCharArray();
			Arrays.sort(charArray);
			return new String(charArray);
		}));

		output3.forEach((k, v) -> {
			String key = k;
			System.out.println(k + v);
		});



		IntStream
		.range(0, 10)
		.boxed();



		Object s = "ss";
		String result = switch (s) {
		case null -> "saxsax";
		case String ss -> ss.toLowerCase();
		default -> throw new IllegalArgumentException("Unexpected value: " + s);
		};


		Map<String, Optional<Employee>> output4 = List.of(
				new Employee("RAM", 1, "DEP1", 100),
				new Employee("JHON", 2, "DEP1", 200),
				new Employee("ALAN", 2, "DEP2", 300)
				).
				stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

		output4.forEach((k, v) -> {
			v.ifPresent((e)-> System.out.print(k + e.getSalary()));
		});
	}


	public static void springBoot()
	{
		// @GetMapping("/{id}") @PathVariable Long id

		// @RequestBody Employee emp

		/**
		 *  @Around("@annotation(com.example.TrackAction)")
		    	  public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {	
		    	     Invoke methhod - joinPoint.process
		    	     methodName : joinPoint.getSignature
		    	     arg: joinPoint.getArge()
		 */

		/**
		 * @After("execution(* com.example.PaymentService.*(..))")
				    public void auditLog(JoinPoint joinPoint) {
				        System.out.println("📘 [AUDIT] Method completed: " + joinPoint.getSignature());
				    }
		 */

		/**
		 * @AfterThrowing(
				        pointcut = "execution(* com.example.PaymentService.*(..))",
				        throwing = "ex"
				    )
				    public void logError(JoinPoint joinPoint, Throwable ex) {
				        System.out.println("❌ Exception in: " + joinPoint.getSignature());
				        System.out.println("🔴 Error: " + ex.getMessage());
				    }
		 */

		/**
		 * @AfterReturning(
		        pointcut = "execution(* com.example.UserService.getUserName(..))",
				        returning = "result"
				    )
				    public void logAfterReturn(JoinPoint joinPoint, Object result) {
				        System.out.println("✅ Method: " + joinPoint.getSignature());
				        System.out.println("🟢 Returned: " + result);
				    }
		 */
	}

	public static void mysql()
	{

		/**
		 * 3rd Highest Salary
		 * id name salary
		 * 
		 * 
		 * 1st -> SELECT * from employee order by salary desc limit 1 OFFSET 2
		 * 
		 * 
		 * 2nd 
		 * 
		 *  WITH rank_salary as (
		 *    SELECT *, RANK() over (order by salary desc) as salaryRank from employee
		 *  )
		 *  SELECT * from rank_salary where salaryRank = 3;
		 * 
		 * 
		 * 
		 * 3rd highest by department
		 * 
		 * WITH rank_salary AS (
			    SELECT *, DENSE_RANK() OVER (PARTITION BY department_id ORDER BY salary DESC) AS salaryRank
			    FROM employee
			)
			SELECT * FROM rank_salary WHERE salaryRank = 3;
		 * 
		 * 
		 * Dublicate with rows
		 * 
		 * SELECT ee.*
			FROM employee ee
			JOIN (
			    SELECT name
			    FROM employee
			    GROUP BY name
			    HAVING COUNT(*) > 1
			) e ON ee.name = e.name;
		 * 
		 * 
		 */
		
		
		
		/**
		 * DELIMETER
		 * CREATE PROCEDURE(IN name VARCHAR(10), OUT result VARCHAR(10))
		 * BEGIN
		 *  SET result = a + b;
		 *  
		 * END
		 * DELIMETER;
		 * 
		 * SET @result = 0;
		 * CALL add_numbers(10, 20, @result);
		 * 
		 * 
		 * 
		 * 
		 * 
         * CREATE FUNCTION ADD(a Int)
         * RETURN INT
         * DETERMINISTIC // Always return the same result for givig input
         * BEGIN
         * return a + 5;
         * END
		 * 
		 * 
		 * 
		 */
		
		
		/**
		 * Data reduncay - CRUD Operation
		 * 
		 *  1NF – First Normal Form
		 *    Ensure atomic values (no multivalued or nested fields).
		 *    Each column should contain only one value per row.
		 *    
		 *  2NF -   
		 *   Remove partial dependency (non-key column should depend on full primary key, not just part of it).
		 *   Usually applies to composite primary keys.
		 *   
		 *  3NF – Third Normal Form
		 *   Remove transitive dependencies: non-key columns should depend only on the primary key. 
		 *   
		 *  
		 *  4Nf
		 *   Multi-Valued Dependency (Remove Catesion) - student can entroll multie -> project -> and can enroll multipelr course 
		 *    
		 *  5nf - pjnf (Project JOIN)
		 *   It cannot be further decomposed into smaller tables without losing information when joined back 
		 *   
		 *   
		 *  EG
		 *  CREATE TABLE orders (
			  id INT,
			  customer_name VARCHAR(100),
			  customer_email VARCHAR(100),
			  product_name VARCHAR(100),
			  quantity INT
			); 
			
			
			If a customer places multiple orders, their name and email will be repeated in every row.
			
			
			
			CREATE TABLE customers (
			  id INT PRIMARY KEY,
			  name VARCHAR(100),
			  email VARCHAR(100)
			);
			
			CREATE TABLE products (
			  id INT PRIMARY KEY,
			  name VARCHAR(100)
			);
			
			CREATE TABLE orders (
			  id INT PRIMARY KEY,
			  customer_id INT,
			  product_id INT,
			  quantity INT,
			  FOREIGN KEY (customer_id) REFERENCES customers(id),
			  FOREIGN KEY (product_id) REFERENCES products(id)
			);
		 */

	}	
	
	public static void rabbitMQ() {
		
		/**
		 * 	Component	Description
			Producer	The sender of messages.
			Consumer	The receiver of messages.
			Queue		Temporary storage for messages until consumed.
			Exchange	Routes messages to queues based on rules.
			Binding		A rule connecting exchange to queue.
			Routing 	Key	A key used by exchange to route messages.
			Broker	The RabbitMQ server. Manages queues, exchanges, etc.
		 */
		
		/**
		 * 	📦 Types of Exchanges
			Exchange Type	Description
				Direct	Routes messages to queues using exact routing key match.
				Topic	Uses pattern matching (e.g. user.*, order.#).
				Fanout	Broadcasts message to all bound queues.
				Headers	Uses message headers (less common).
		 */
		
		
		/**
		 * @Service
			public class MessageProducer {

    		@Autowired
    		private AmqpTemplate amqpTemplate;

			public void sendMessage(String message) {
			        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, message);
			        System.out.println("Sent message: " + message);
			    }
			}
			
			
			@Service
			public class MessageConsumer {
			
			    @RabbitListener(queues = RabbitMQConfig.QUEUE)
			    public void receiveMessage(String message) {
			        System.out.println("Received message: " + message);
			    }
			}
		 */
		
		
	}
	
	
	public static void javaRetrantLock() {
		
		
		
	}
	
	
	public static void mysqlLock() {
		
		/**
		 * Shared Lock (S): Read only 
		 *   SELECT ... LOCK IN SHARE MODE.
		 *   
		 *
		 * START TRANSACTION;
			 SELECT * FROM employee WHERE id = 1 LOCK IN SHARE MODE;  
		 *   -- Does not yet COMMIT
		 *   
		 * START TRANSACTION;
			 UPDATE employee SET salary = 6000 WHERE id = 1;
			 
		 * T2 will be blocked at the UPDATE statement.
		 *   
		 * - LOCK IN SHARE MODE does not allow you to update the locked row unless you escalate the lock.  
		 * - Prevents others from modifying the row.
		 * - readers can read  
		 * - You cannot update this row later in the same transaction.  
		 *   
		 * Exclusive Lock (X):  Read + Write
		 *    SELECT ... FOR UPDATE.
		 *   
		 * - Prevents others from reading with any lock  
		 * - You can safely update the row in the same transaction.  
		 */
		
	}
}

class Employee
{
	private String name;

	private Integer id;

	private String department;

	private Integer salary;

	public Integer getSalary() {
		return salary;
	}

	public void setSalary(Integer salary) {
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}



	public Employee(String name, Integer id, String department, Integer salary) {
		this.name = name;
		this.id = id;
		this.department = department;
		this.salary = salary;
	}
}



