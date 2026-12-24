package io.mosip.idrepository.core.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * The Class RequestDTO - response DTO containing additional fields for request
 * field in {@code IdRequestDTO}.
 *
 * @author Manoj SP
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RequestDTO extends BaseRequestResponseDTO {

	private String registrationId;
	
	private String uin;
	
	private String nin;

	@JsonProperty("status_target_code")
	private String statusTargetCode;
	
	@Deprecated(since = "1.1.4")
	private String biometricReferenceId;
}
