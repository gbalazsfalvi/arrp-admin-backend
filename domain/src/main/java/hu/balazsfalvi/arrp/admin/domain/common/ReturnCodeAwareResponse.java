package hu.balazsfalvi.arrp.admin.domain.common;

public class ReturnCodeAwareResponse {
	private Integer rc;

	public ReturnCodeAwareResponse(Integer rc) {
		this.rc = rc;
	}

	public Integer getRc() {
		return rc;
	}

	public boolean isOk() {
		return rc == 0;
	}
}
