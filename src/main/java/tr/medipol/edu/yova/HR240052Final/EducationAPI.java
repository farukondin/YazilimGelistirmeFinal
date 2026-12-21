package tr.medipol.edu.yova.HR240052Final;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/education")
public class EducationAPI {
	private List<Education> educationList = new ArrayList<>();

	@PostMapping("/add")
	public String addEducation(@RequestBody Education education) {

		if (education.getEducationName() == "" || education.getInstructorName() == ""
				|| education.getEducationType() == "") {

			return "Eğitim adı, eğitmen adı ve eğitim türü zorunludur.";
		}
		if (education.getEducationName() == null) {
		    throw new RuntimeException("Eğitim adı zorunludur.");
		}

		if (education.getEducationType().equalsIgnoreCase("Kurs")) {

			if (education.getStartDate() == null || education.getEndDate() == null) {

				return "Kurs için başlangıç ve bitiş tarihleri zorunludur.";
			}

			if (education.getEndDate().isBefore(education.getStartDate())) {
				return "Bitiş tarihi başlangıç tarihinden önce olamaz.";
			}

		} else if (education.getEducationType().equalsIgnoreCase("Seminer")) {

			if (education.getEducationDate() == null) {
				return "Seminer için eğitim tarihi zorunludur.";
			}

		} else {
			return "Geçersiz eğitim türü. Kurs veya Seminer giriniz.";
		}

		educationList.add(education);

		return "Eğitim başarıyla eklendi.";
	}

	@GetMapping("/list")
	public List<Education> getEducationList() {

		return educationList;
	}
}
