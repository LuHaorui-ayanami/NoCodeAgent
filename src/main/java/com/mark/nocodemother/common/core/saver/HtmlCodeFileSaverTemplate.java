package com.mark.nocodemother.common.core.saver;

import cn.hutool.core.util.StrUtil;
import com.mark.nocodemother.ai.model.HtmlCodeResult;
import com.mark.nocodemother.model.enums.CodeGenTypeEnum;
import com.mark.nocodemother.exception.BusinessException;
import com.mark.nocodemother.exception.ErrorCode;

/**
 * HTML代码文件保存器
 *
 */
public class HtmlCodeFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult> {

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFiles(HtmlCodeResult result, String baseDirPath) {
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
    }

    @Override
    protected void validateInput(HtmlCodeResult result) {
        super.validateInput(result);
        // HTML 代码不能为空
        if (StrUtil.isBlank(result.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML 代码不能为空");
        }
    }
}
