package dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*5. Update course fees

Update fees of a specific course offered by an institute.

Input
Institute ID
Course Name
New Fees
Example
{
   "instituteId":1,
   "courseName":"Java Full Stack",
   "fees":60000
}
*/
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateFeesDto {
	private Long instituteId;
	private String courseName;
	private Double fees;
}
