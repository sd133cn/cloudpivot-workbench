// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * cloudpivot站内信消息相关的接口
 * 
 * @author baowh
 */
public interface StationMessageFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    void createStationMessage(com.authine.cloudpivot.engine.api.model.dto.MessageDTO messageDTO);
    void updateReadState(java.util.List<String> messageIdList);
    void updateReadStateAll(String userId, String messageType);
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.StationMessageModel> searchStationMessages(String searchWord, String userId, String messageType, String readState, org.springframework.data.domain.Pageable pageable);
}
